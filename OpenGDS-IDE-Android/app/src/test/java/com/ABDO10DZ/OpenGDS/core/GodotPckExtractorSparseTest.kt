package com.ABDO10DZ.OpenGDS.core

import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import java.io.RandomAccessFile
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.charset.StandardCharsets
import java.nio.file.Files
import java.security.MessageDigest

class GodotPckExtractorSparseTest {
    @Test
    fun rebuildUpdatesSparseIndexSizeAndMd5WhenGdcChangesLength() {
        val temporary = Files.createTempDirectory("opengds-sparse-pck").toFile()
        try {
            val project = File(temporary, "project").apply { mkdirs() }
            val assets = File(project, "assets").apply { mkdirs() }
            val gdc = File(assets, "Managers/NakamaManager.gdc").apply {
                parentFile?.mkdirs()
                writeBytes(byteArrayOf(1, 2, 3, 4))
            }
            val pck = File(assets, "assets.sparsepck")
            writeSparsePck(pck, "Managers/NakamaManager.gdc", gdc.readBytes())

            val extracted = GodotPckExtractor.extractPacks(project)
            assertEquals(1, extracted.size)
            assertTrue(extracted.single().message, extracted.single().message.contains("sparse bundle v4"))
            assertEquals(1, extracted.single().extracted)
            assertEquals(0, extracted.single().skipped)
            assertTrue("the indexed GDC should be owned by the sparse index", GodotPckExtractor.canRebuild(project, gdc))

            val editedBytes = ByteArray(8193) { index -> ((index * 31) and 0xff).toByte() }
            gdc.writeBytes(editedBytes)

            val originalIndexSize = pck.length()
            val message = GodotPckExtractor.rebuildForFile(project, gdc)
            assertTrue(message, message.contains("Rebuilt sparse PCK index"))
            assertEquals("sparse index rebuild must not append or move payload data", originalIndexSize, pck.length())
            assertTrue("the original PCK should be retained as a backup", File(pck.parentFile, pck.name + ".bak").isFile)

            val entry = readFirstSparseEntry(pck)
            assertEquals("Managers/NakamaManager.gdc", entry.path)
            assertEquals(0L, entry.offset)
            assertEquals(editedBytes.size.toLong(), entry.size)
            assertArrayEquals(MessageDigest.getInstance("MD5").digest(editedBytes), entry.md5)
            assertEquals(0L, entry.flags)
            assertEquals(6, readPackFlags(pck))
            assertArrayEquals(editedBytes, gdc.readBytes())
            assertTrue("the updated sparse index should remain rebuildable", GodotPckExtractor.canRebuild(project, gdc))
        } finally {
            temporary.deleteRecursively()
        }
    }

    @Test
    fun sparseBundleWithMissingExternalResourceIsNotMarkedRebuildable() {
        val temporary = Files.createTempDirectory("opengds-sparse-missing").toFile()
        try {
            val project = File(temporary, "project").apply { mkdirs() }
            val assets = File(project, "assets").apply { mkdirs() }
            val gdc = File(assets, "Managers/NakamaManager.gdc").apply {
                parentFile?.mkdirs()
                writeBytes(byteArrayOf(9, 8, 7))
            }
            val pck = File(assets, "assets.sparsepck")
            writeSparsePck(pck, "Managers/NakamaManager.gdc", gdc.readBytes())
            assertTrue(gdc.delete())

            val result = GodotPckExtractor.extractPacks(project).single()
            assertEquals(0, result.extracted)
            assertEquals(1, result.skipped)
            try {
                GodotPckExtractor.rebuildAll(project)
                throw AssertionError("rebuildAll should reject a sparse bundle with missing resources")
            } catch (expected: IllegalStateException) {
                assertTrue(expected.message.orEmpty().contains("partially extracted"))
            }
        } finally {
            temporary.deleteRecursively()
        }
    }

    private data class SparseEntry(
        val path: String,
        val offset: Long,
        val size: Long,
        val md5: ByteArray,
        val flags: Long
    )

    private fun writeSparsePck(destination: File, path: String, payload: ByteArray) {
        val encodedPath = path.toByteArray(StandardCharsets.UTF_8)
        val paddedPathLength = ((encodedPath.size + 3) / 4) * 4
        RandomAccessFile(destination, "rw").use { output ->
            output.setLength(0L)
            output.write("GDPC".toByteArray(StandardCharsets.US_ASCII))
            output.writeU32(4)  // PCK format v4.
            output.writeU32(4)  // Godot engine major.
            output.writeU32(7)  // Godot engine minor.
            output.writeU32(2)  // Godot engine patch.
            output.writeU32(6)  // Relative file base + sparse bundle.
            output.writeU64(0)  // Sparse entries refer to external files.
            output.writeU64(104) // Directory immediately follows the 104-byte header.
            repeat(16) { output.writeU32(0) }

            output.writeU32(1)
            output.writeU32(paddedPathLength.toLong())
            output.write(encodedPath)
            repeat(paddedPathLength - encodedPath.size) { output.write(0) }
            output.writeU64(0)
            output.writeU64(payload.size.toLong())
            output.write(MessageDigest.getInstance("MD5").digest(payload))
            output.writeU32(0)
            output.fd.sync()
        }
    }

    private fun readFirstSparseEntry(file: File): SparseEntry {
        val bytes = file.readBytes()
        val input = ByteBuffer.wrap(bytes).order(ByteOrder.LITTLE_ENDIAN)
        input.position(input.getLong(32).toInt())
        val count = input.int
        assertEquals(1, count)
        val pathLength = input.int
        val pathBytes = ByteArray(pathLength)
        input.get(pathBytes)
        val path = String(pathBytes, StandardCharsets.UTF_8).trimEnd('\u0000')
        val offset = input.long
        val size = input.long
        val md5 = ByteArray(16)
        input.get(md5)
        val flags = input.int.toLong() and 0xffff_ffffL
        return SparseEntry(path, offset, size, md5, flags)
    }

    private fun readPackFlags(file: File): Int =
        ByteBuffer.wrap(file.readBytes()).order(ByteOrder.LITTLE_ENDIAN).getInt(20)

    private fun RandomAccessFile.writeU32(value: Long) {
        write((value and 0xff).toInt())
        write(((value ushr 8) and 0xff).toInt())
        write(((value ushr 16) and 0xff).toInt())
        write(((value ushr 24) and 0xff).toInt())
    }

    private fun RandomAccessFile.writeU32(value: Int) = writeU32(value.toLong())

    private fun RandomAccessFile.writeU64(value: Long) {
        writeU32(value and 0xffff_ffffL)
        writeU32((value ushr 32) and 0xffff_ffffL)
    }
}
