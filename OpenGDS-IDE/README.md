# OpenGDS-IDE 1.0.3

A desktop workspace for GDScript and OpenGDS GDSC v100/v101 tooling, with detection and optional GDRE Tools support for legacy Godot bytecode revisions 1–13. It combines the OpenGDS Python core with Godot's own CLI, GDScript Language Server (LSP), Debug Adapter Protocol (DAP), and project/package utilities.

> **Scope statement:** this is a feature-rich development build, not a claim of complete parity with the Godot Editor or VS Code. The IDE writes GDSC v100/v101 natively; older bytecode revisions are routed through GDRE Tools with an explicit engine target. The bundled OpenGDS core is not a replacement for Godot's full parser, semantic analyzer, type checker, importer, or project exporter. Use Godot validation and the engine itself for engine-level correctness.

## Get started on Windows

1. Download and extract the complete ZIP into a normal writable folder. Do not run it from the ZIP preview.
2. Install Python 3.10 or newer.
3. Double-click **`launch_windows.bat`**.
4. On first run it creates `.venv`, installs PySide6 and the portable `zstandard` wheel, verifies Qt and Zstandard imports, and launches the IDE. A network connection is needed for the first dependency installation.
5. Later, double-click `launch_windows.bat` again.

The dependency set includes the portable `zstandard` Python wheel, avoiding the separate `libzstd.dll` dependency that caused compressed compilation to fail in some Windows setups. The bundled core can also use a system `libzstd` (or, as a final compatibility fallback, the `zstd` CLI) when used outside the standard launcher.

To install without opening the IDE, run `setup_windows.bat` or `launch_windows.bat --setup-only`.

**Avoid `python main.py` with your system Python on a fresh extraction.** That interpreter may not have PySide6 or Zstandard. After setup, use `.venv\Scripts\python.exe main.py` or the launcher.

If startup still fails after dependencies are installed, `launch_windows.bat` now prints the process exit code and points to the diagnostic files in `%USERPROFILE%\.opengds-ide\logs`. Direct `python main.py` startup exceptions also print a traceback and are saved to `startup-crash.log`; include that file when reporting a startup failure.

## Linux and macOS

```bash
chmod +x launch_linux.sh
./launch_linux.sh
```

The launcher creates `.venv`, installs requirements, checks PySide6/Zstandard, then starts the IDE. Some Linux distributions may require OS-level Qt platform libraries. On macOS, configure the executable inside the Godot `.app` bundle, usually `Godot.app/Contents/MacOS/Godot`.

## Manual setup

```bash
python -m venv .venv
# Windows: .venv\Scripts\activate
# Linux/macOS: source .venv/bin/activate
python -m pip install --upgrade pip
python -m pip install -r requirements.txt
python main.py
```

## Responsive, detachable workspace panels

The editor is the central widget and Explorer, Source Control, Code Insight, AI Assistant, and the Log / Debug Console are native PySide6 `QDockWidget` panels. Each panel can be closed from its title bar and restored from **View → Panels** without losing its contents. Drag a title bar outside the main window to detach it into an independent floating window; drag it back onto the docking guides to reattach it. Panels can be moved to any side, nested, or tabified. **View → Move Panel to Separate Window** and **View → Dock Panel Back** provide explicit menu commands as alternatives to dragging. **View → Restore Default Panel Layout** resets all five panels to their original positions. Dock positions, visibility, tab groups, and floating-window geometry persist between sessions.

The Source Control panel has a vertical scroll viewport for its change list and commit controls; the AI composer has its own bounded scroll viewport and compact layout breakpoints, so shrinking a panel does not force controls to overlap. In narrow AI panes, the editor-selection option remains available from the Context menu. Native dock resizing and floating-window geometry adapt to the available workspace size.

## Project/workspace handling

The File menu can open:

- `file.ogds` or another `.ogds` descriptor;
- a Godot `project.godot` file;
- any directory, even when it contains neither descriptor.

When opening a plain directory, OpenGDS creates an in-memory workspace; it does not add files until you explicitly create/save a descriptor. Use **File → Create / Save OpenGDS Workspace (.ogds)** to write one. See [`docs/OGDS_FORMAT.md`](docs/OGDS_FORMAT.md) for the format.

### `.ogds` versus `project.godot`

`.ogds` is OpenGDS-IDE metadata: workspace root, compiler defaults, output paths, Godot executable, debug preferences and editor preferences. It can make a directory a first-class OpenGDS workspace without a Godot project. It **does not replace** `project.godot` for the Godot engine. Godot commands that require a project (`--path`, editor, project run, import, export and runtime debugging) still require a valid `project.godot` file. OpenGDS compilation, decompilation, inspection and static GDSC analysis do not require it.

## GDScript and GDSC workflows

OpenGDS menu and explorer context actions expose the bundled core:

| Action | Input | Result |
|---|---|---|
| Compile | `.gd` or a folder/project | GDSC v100/v101; legacy revisions through GDRE Tools |
| Decompile | `.gdc` or a folder/project | reconstructed `.gd` source |
| Info / validate | `.gdc` | header, hash, compression, counts and supported-structure validation |
| Static debug | `.gdc` or `.gd` | token-context report and source-line breakpoint mapping |
| Audit | `.gdc` or folder | heuristic secret, URL and sensitive-API findings |
| Disassemble | `.gdc` or folder | token stream report |
| Constants | `.gdc` or folder | constant pool report |
| Hex dump | `.gdc` or folder | decoded payload hexadecimal report |
| Diff | two `.gdc` files | structural/token comparison |
| Advanced CLI | any core command/arguments | direct access to the bundled CLI options |

Double-clicking a `.gdc` file runs **OpenGDS info** automatically. The report tab has Decompile, Static Debug, Runtime Debug, Audit, Disassemble, Constants, Hex Dump and Compare actions. A `.gdc` is always treated as binary data; it is never decoded as editor UTF-8 text.

### Entire-project compile/decompile

- **Compile entire project** recursively scans `.gd` source and writes `.gdc` into the configured output directory (default `.opengds/compiled`), preserving relative folders.
- **Decompile all project GDSC** collects `.gdc` under the project and the configured compiled-output directory, including an output directory outside the project, and reconstructs `.gd` under the selected destination.
- Existing output files are skipped unless overwrite is enabled. Continue-on-error is configurable. Every file result is included in the operation summary/log.
- IDE debug-cache and decompile working areas are excluded from source scans to avoid accidental recursion.

# OpenGDS-IDE 1.0.3

A desktop workspace for GDScript and OpenGDS GDSC v100/v101 tooling, with detection and optional GDRE Tools support for legacy Godot bytecode revisions 1–13. It combines the OpenGDS Python core with Godot's own CLI, GDScript Language Server (LSP), Debug Adapter Protocol (DAP), and project/package utilities.

> **Scope statement:** this is a feature-rich development build, not a claim of complete parity with the Godot Editor or VS Code. The IDE writes GDSC v100/v101 natively; older bytecode revisions are routed through GDRE Tools with an explicit engine target. The bundled OpenGDS core is not a replacement for Godot's full parser, semantic analyzer, type checker, importer, or project exporter. Use Godot validation and the engine itself for engine-level correctness.

## Get started on Windows

1. Download and extract the complete ZIP into a normal writable folder. Do not run it from the ZIP preview.
2. Install Python 3.10 or newer.
3. Double-click **`launch_windows.bat`**.
4. On first run it creates `.venv`, installs PySide6 and the portable `zstandard` wheel, verifies Qt and Zstandard imports, and launches the IDE. A network connection is needed for the first dependency installation.
5. Later, double-click `launch_windows.bat` again.

The dependency set includes the portable `zstandard` Python wheel, avoiding the separate `libzstd.dll` dependency that caused compressed compilation to fail in some Windows setups. The bundled core can also use a system `libzstd` (or, as a final compatibility fallback, the `zstd` CLI) when used outside the standard launcher.

To install without opening the IDE, run `setup_windows.bat` or `launch_windows.bat --setup-only`.

**Avoid `python main.py` with your system Python on a fresh extraction.** That interpreter may not have PySide6 or Zstandard. After setup, use `.venv\Scripts\python.exe main.py` or the launcher.

If startup still fails after dependencies are installed, `launch_windows.bat` now prints the process exit code and points to the diagnostic files in `%USERPROFILE%\.opengds-ide\logs`. Direct `python main.py` startup exceptions also print a traceback and are saved to `startup-crash.log`; include that file when reporting a startup failure.

## Linux and macOS

```bash
chmod +x launch_linux.sh
./launch_linux.sh
```

The launcher creates `.venv`, installs requirements, checks PySide6/Zstandard, then starts the IDE. Some Linux distributions may require OS-level Qt platform libraries. On macOS, configure the executable inside the Godot `.app` bundle, usually `Godot.app/Contents/MacOS/Godot`.

## Manual setup

```bash
python -m venv .venv
# Windows: .venv\Scripts\activate
# Linux/macOS: source .venv/bin/activate
python -m pip install --upgrade pip
python -m pip install -r requirements.txt
python main.py
```

## Responsive, detachable workspace panels

The editor is the central widget and Explorer, Source Control, Code Insight, AI Assistant, and the Log / Debug Console are native PySide6 `QDockWidget` panels. Each panel can be closed from its title bar and restored from **View → Panels** without losing its contents. Drag a title bar outside the main window to detach it into an independent floating window; drag it back onto the docking guides to reattach it. Panels can be moved to any side, nested, or tabified. **View → Move Panel to Separate Window** and **View → Dock Panel Back** provide explicit menu commands as alternatives to dragging. **View → Restore Default Panel Layout** resets all five panels to their original positions. Dock positions, visibility, tab groups, and floating-window geometry persist between sessions.

The Source Control panel has a vertical scroll viewport for its change list and commit controls; the AI composer has its own bounded scroll viewport and compact layout breakpoints, so shrinking a panel does not force controls to overlap. In narrow AI panes, the editor-selection option remains available from the Context menu. Native dock resizing and floating-window geometry adapt to the available workspace size.

## Project/workspace handling

The File menu can open:

- `file.ogds` or another `.ogds` descriptor;
- a Godot `project.godot` file;
- any directory, even when it contains neither descriptor.

When opening a plain directory, OpenGDS creates an in-memory workspace; it does not add files until you explicitly create/save a descriptor. Use **File → Create / Save OpenGDS Workspace (.ogds)** to write one. See [`docs/OGDS_FORMAT.md`](docs/OGDS_FORMAT.md) for the format.

### `.ogds` versus `project.godot`

`.ogds` is OpenGDS-IDE metadata: workspace root, compiler defaults, output paths, Godot executable, debug preferences and editor preferences. It can make a directory a first-class OpenGDS workspace without a Godot project. It **does not replace** `project.godot` for the Godot engine. Godot commands that require a project (`--path`, editor, project run, import, export and runtime debugging) still require a valid `project.godot` file. OpenGDS compilation, decompilation, inspection and static GDSC analysis do not require it.

## GDScript and GDSC workflows

OpenGDS menu and explorer context actions expose the bundled core:

| Action | Input | Result |
|---|---|---|
| Compile | `.gd` or a folder/project | GDSC v100/v101; legacy revisions through GDRE Tools |
| Decompile | `.gdc` or a folder/project | reconstructed `.gd` source |
| Info / validate | `.gdc` | header, hash, compression, counts and supported-structure validation |
| Static debug | `.gdc` or `.gd` | token-context report and source-line breakpoint mapping |
| Audit | `.gdc` or folder | heuristic secret, URL and sensitive-API findings |
| Disassemble | `.gdc` or folder | token stream report |
| Constants | `.gdc` or folder | constant pool report |
| Hex dump | `.gdc` or folder | decoded payload hexadecimal report |
| Diff | two `.gdc` files | structural/token comparison |
| Advanced CLI | any core command/arguments | direct access to the bundled CLI options |

Double-clicking a `.gdc` file runs **OpenGDS info** automatically. The report tab has Decompile, Static Debug, Runtime Debug, Audit, Disassemble, Constants, Hex Dump and Compare actions. A `.gdc` is always treated as binary data; it is never decoded as editor UTF-8 text.

### Entire-project compile/decompile

- **Compile entire project** recursively scans `.gd` source and writes `.gdc` into the configured output directory (default `.opengds/compiled`), preserving relative folders.
- **Decompile all project GDSC** collects `.gdc` under the project and the configured compiled-output directory, including an output directory outside the project, and reconstructs `.gd` under the selected destination.
- Existing output files are skipped unless overwrite is enabled. Continue-on-error is configurable. Every file result is included in the operation summary/log.
- IDE debug-cache and decompile working areas are excluded from source scans to avoid accidental recursion.

The unchanged `OpenGDS.py` CLI currently exposes `info`, `comp`, `dcmp`, `hexdump`, `audit`, `consts`, `disasm`, `dbg`, and `diff`. The desktop IDE adds an isolated `gdsc_compat.py` adapter: v100 (Godot 4.3–4.4) is normalized to the v101 decoder/token model for analysis and can be emitted by reversible token/header conversion; v101 (Godot 4.5+) remains native. Godot 4.0–4.2 did not emit compiled GDSC `.gdc` scripts. Legacy revisions 1–13 (Godot 1.x–3.5) are detected and routed to the optional GDRE Tools adapter using an exact engine release or commit, rather than being misread as v101. The compiler settings also expose a GDRE/custom target; enter an exact engine release or commit (for example `3.5.0`, `4.3.0`, or a commit hash) and configure `GDRE_TOOLS` or put `gdre_tools` on `PATH` to compile it. The upstream compiler performs tokenizer and token-buffer serialization; it does not implement the complete Godot compiler or semantic checker. Decompiled output cannot restore comments that were discarded from bytecode or guarantee original formatting. See the upstream [OpenGDS project](https://github.com/ABDO10DZ/OpenGDS) for core behavior and format scope.

## Godot integration

Configure a Godot editor executable in **Tools → Settings → General**, or let the IDE search `PATH` for `godot` / `godot4`.

Available integration includes:

- Launch Godot Editor with the workspace and configured LSP/DAP ports.
- Godot LSP for server completion and diagnostics (default `127.0.0.1:6005`).
- Godot DAP for breakpoints, continue/pause, step over/into/out, call stack, scopes/variables and watch expressions (default `127.0.0.1:6006`).
- Godot local runtime run/debug; source breakpoints are forwarded with Godot's `--breakpoints=source::line` syntax.
- Godot `--check-only` parse validation for current or all `.gd` files. It is a parse check, not an OpenGDS `.gdc` compiler.
- Headless project import (`--import`), PCK export (`--export-pack`), debug build (`--export-debug`) and release build (`--export-release`), using existing export presets. These are Godot engine import/export operations; OpenGDS `comp` remains the operation that writes the separate GDSC `.gdc` container.
- **Custom Godot CLI arguments** for additional engine options (conversion, doctool, benchmarking, custom headless jobs, etc.). The command is launched without a shell.
- OpenGDS core runtime debug with `--godot`, and lifecycle breakpoints with `--interrupt`. This is separate from LSP/DAP. When selecting a `.gd`, the IDE compiles an uncompressed temporary `.gdc` and passes the matching `res://` source mapping to OpenGDS. The engine owns runtime execution and stepping.

LSP/DAP require the project to be open in Godot Editor and the corresponding editor servers enabled. OpenGDS core runtime debugger also requires `project.godot`. A plain workspace can still use the OpenGDS compiler/decompiler/inspection tools.

Godot's CLI options are version/build dependent. `--check-only` is documented for use with `--script`; `--import`, export flags, `--debug`, and breakpoints are documented in the official [Godot command-line reference](https://docs.godotengine.org/en/latest/tutorials/editor/command_line_tutorial.html). The IDE's **Custom Godot CLI Arguments** entry is the escape hatch for flags not represented by a dedicated button.

## Packages and archives

- **PCK:** inspect and extract Godot PCK v2-v4, including standalone `.pck` and embedded PCK data appended to executables. Embedded scanning is not restricted to `.exe` suffixes. The parser validates directory metadata and entry bounds before extraction.
- **ZIP / APK:** list and extract ZIP-compatible packages, including APK containers.
- **Project snapshot:** make a ZIP of a project while excluding Git, Godot and IDE caches by default.

Extraction is path-traversal protected, verifies PCK entry MD5 values, uses temporary files before replacement, and enforces per-file and total extraction limits. Encrypted PCK directories cannot be listed without the authorized key; encrypted, removal and delta entries are not extracted. APK signing, rebuilding, decryption and Android package analysis are not implemented. This is a package reader/extractor, not a full Android reverse-engineering toolkit.

## Editor navigation and layout

Editor documents use movable, closable tabs with modified-state markers and a tab context menu (close, close others, close to the right, copy path and reveal in Explorer). **Ctrl+P** opens Quick Open, **Ctrl+Shift+P** opens the searchable Command Palette, and **Ctrl+G** opens Go to Line; **Ctrl+PageUp / Ctrl+PageDown** navigates tabs. The workspace uses native, movable, closable and floatable PySide6 docks around the central editor: Explorer and Source Control start on the left, Code Insight and AI Assistant on the right, and the Log / Debug Console at the bottom. Drag dock title bars to rearrange or tabify panels; drag outside the main window to create separate tool windows; drag onto the main-window docking guides to reattach them. Use the title-bar close button or **View → Panels** to hide and restore any panel. **View → Restore Default Panel Layout** returns to the standard arrangement. The full dock state—including visibility, areas, tab groups and floating-window geometry—is persisted between sessions. Editor tabs remain independently movable and closable.

## Settings

Settings are divided into General, Editor, Language Server, Debugging, Compiler and Advanced:

- theme, font, font size, tab width, autosave and interval;
- editor auto-pairs, auto-indent, completion, line numbers, breakpoint gutter and word wrap;
- OpenGDS core path and Godot executable path. From **Tools → Update OpenGDS Core…**, select either an updated `OpenGDS.py` (requires an available Python interpreter) or a standalone `opengds-cli.exe` (runs directly without Python). A packaged GUI can use an external CLI executable instead of its embedded core; the CLI executable is validated before it becomes active.
- LSP/DAP endpoints, auto-connect, remote debugger port;
- legacy runtime debugger headless/interrupt/frame callbacks, scene, source override, extra Godot args, dry-run;
- static debug context/token limits;
- GDSC compression, tokenizer tab size, overwrite, continue-on-error, output directory and optional Godot validation;
- hidden-file visibility, command timeout and log viewer record limit.

## Explorer colors and file actions

- `.gd` source: green
- `.gdc` compiled GDSC: red
- `project.godot`, `.ogds`, `.godot` metadata/cache: blue

Double-click folders to expand their tree. Right-click files/folders for create, rename, delete, reveal/copy path, compile/decompile, inspect and debugger actions.

## Detailed logging

The bottom log/debug console is a native dock and is visible by default. It supports category filtering, text search and a clear-view action. Clear-view does not delete saved logs. Logs are under `~/.opengds-ide/logs/` by default; set `OPENGDS_LOG_DIR` to override it.

- `opengds-ide.log`: GUI operations, Python/Qt errors, OpenGDS subprocess output, Godot stdout/stderr, diagnostics, LSP and DAP.
- `core.log`: raw OpenGDS core records/tracebacks. Newly appended core records are merged into the GUI log stream after commands finish.

The log files rotate at 8 MiB with up to eight backups. Categories use distinct colors: CORE, GUI, GODOT_ENGINE, GODOT_ENGINE_ERR, GODOT_DEBUG, GDSCRIPT, GDSC, PYTHON, LOGIC, LSP, DAP, BUILD, FILE, ARCHIVE and SYSTEM.

Godot output is captured when the IDE launches the engine/editor; DAP output events are recorded when attached. An unrelated engine process not launched by or connected to this IDE cannot be monitored.

## Verification

Run from the extracted project root:

```bash
python -m py_compile *.py tests/*.py
python -m unittest discover -s tests -v
bash -n launch_linux.sh
```

The included tests cover compiler/decompiler round trips, info reports, core error logs, zstandard adapter behavior, project discovery/descriptors, batch compile/decompile, LSP/DAP framing, PCK/ZIP safety and helper command construction. This build environment does not have PySide6 or a Godot executable, so an actual GUI launch, Windows launcher run, live Godot import/export, and real LSP/DAP/runtime-debug session still need a desktop smoke test.

## Known compatibility boundaries

- Native decoding is v101 in the bundled core and v100 through the IDE compatibility adapter. Legacy revisions 1–13 are recognized and delegated to GDRE Tools; direct native decoding and static token analysis for those legacy versions are not included. Encrypted `.gde` scripts are not supported.
- OpenGDS compilation is not Godot's full parser/type checker. Validate `.gd` source with Godot as a separate step.
- Decompilation reconstructs tokenized source; comments and formatting may be lost.
- Encrypted PCK directories, encrypted PCK entries, delta/removal patches, APK signature manipulation and package decryption are not supported.
- Godot integration depends on the installed engine version and export templates/presets. A configured executable does not guarantee a target export template exists.
- No local runtime smoke test was possible in the packaging environment.

## AI tools, OpenGDS Core and MCP

The built-in AI agent can use the IDE itself through a small allow-listed Qt bridge:
- Read the active workspace, active editor, cursor position and open tabs.
- Open an existing workspace-relative file.
- Navigate the active editor to a line and column.
- Show Explorer, Source Control, Code Insight, AI Assistant or Output panels.

These UI actions run on the Qt GUI thread. They are navigation/view operations only; file writes and command execution continue through the existing proposal-and-approval workflow.

### Architecture tracing and change-impact estimates

The AI can produce a static architecture inventory (`project_architecture_summary`), trace symbol names to indexed files (`project_trace_symbol`), and estimate candidate files affected by a change (`project_change_impact`). The impact estimate combines shared declarations and symbol-name matches. It is deliberately labeled heuristic: it is not a complete dependency graph, call graph, or proof of runtime impact. Refresh the index before analysis when the workspace has changed.

### Persistent project intelligence

The AI agent can build an incremental local symbol index with `project_index_refresh`, inspect its size with `project_index_status`, search declarations/references with `project_symbol_search`, and discover files sharing symbols via `project_related_files`. The index is stored in the user's OS cache (outside the workspace), persists between IDE sessions, and refreshes changed files using file metadata. It stores only symbol names, file paths, line numbers, hashes and metadata—not source contents. Indexing is bounded (5,000 files; 200 KB per file), respects assistant focus, excludes credential paths and common build/cache folders, and does not follow symlinks. Python symbols use AST; other supported languages use conservative declaration patterns, so results are navigational hints rather than a full language semantic graph.

### Git-aware development

The built-in AI agent now has two additional read-only Git tools:
- `git_status` reports the repository branch and changed workspace paths, omitting common credential files and secret directories.
- `git_diff` reads a bounded diff for one workspace-relative file against `HEAD`.

The agent can inspect existing user changes before proposing edits, then re-check the diff after the user approves changes. These tools do not stage, commit, reset, checkout, or push anything. Git operations are invoked with fixed argument arrays (no shell) and require the active workspace to be the repository root.

### Project-aware test and build discovery

The agent exposes `detect_project_tasks` in both Ask and Agent modes. It inspects known manifests and project markers to suggest supported checks for Python/unittest/pytest, npm test scripts, Rust, CMake/CTest and Godot headless editor scans. Discovery does not execute scripts or commands and does not evaluate arbitrary manifest hooks. Returned commands are fixed argument arrays; the agent must submit a selected command through `propose_command`, which remains blocked until the user approves it. The agent can then inspect the real command output and report the result; discovery alone is never reported as a passing test.

### Visible task planning

For multi-step work, the agent can create a bounded plan (up to eight steps) linked to discovered validation tasks. The plan appears in the AI panel's **Task Plan** tab with its goal, ordered steps, and execution policy. Plans are workspace-scoped and reset when the active workspace changes. Creating a plan is non-destructive; each proposed command remains a separate approval decision. The agent is instructed to inspect actual command output and report a passing check only when the approved process exits successfully.
Validation proposals may reference a plan task ID. After the user approves that command, the IDE records its actual exit code and updates the matching plan step to passed or failed; an unapproved proposal never counts as a completed check.

The normal Agent workflow remains approval-gated: file changes and test/build commands are proposals; commands run only after the user approves them. The agent must report actual test output rather than treating a proposed command as a successful test.

### OpenGDS MCP server

OpenGDS-IDE also includes an optional Model Context Protocol (MCP) server for external MCP-compatible clients. Install it separately:

```bash
python -m pip install -r requirements-mcp.txt
python mcp_server.py --workspace /absolute/path/to/project
```

An MCP client can launch that command over stdio. Example client configuration:

```json
{
  "mcpServers": {
    "opengds": {
      "command": "python",
      "args": [
        "/absolute/path/OpenGDS-IDE/mcp_server.py",
        "--workspace",
        "/absolute/path/to/project"
      ]
    }
  }
}
```

The MCP server exposes the six core/file tools `list_project_files`, `read_project_file`, `search_project_text`, `inspect_gdsc`, `decompile_preview`, and `compile_check`, plus the same static project-intelligence helpers available to the built-in agent:

- **Persistent symbol index:** `refresh_project_index`, `project_index_status`, `search_project_symbols`, `summarize_project_architecture`, `trace_project_symbol`, `related_project_files`, and `estimate_change_impact`. It shares the OS-cache index format with the IDE and stores symbol names, kinds, paths, line numbers, hashes and metadata—not source text.
- **Static review:** `review_source_file` and bounded `review_workspace`, with common credential/token patterns redacted from returned snippets.
- **Debugging:** `analyze_project_error` parses pasted diagnostics/stack traces, returns only validated workspace-relative source locations and bounded excerpts, redacts common secrets, and omits external paths.
- **Validation planning:** `discover_validation_tasks` identifies supported project tasks without executing them; `select_relevant_tests` ranks likely Python tests from an explicit bounded list of changed paths. Both return suggestions only.

The MCP server calls the same `OpenGDSBackend` adapter used by the desktop IDE. Decompile returns an in-memory preview; compile validation writes only to a temporary directory and returns the artifact hash. Neither operation changes workspace files. The symbol index is stored in the OS user cache outside the workspace, and index refresh is bounded to 5,000 files and 200 KB per file. Static review is limited to 100 files and 200 findings per request; error text is limited to 100 KB.

MCP intentionally does not expose arbitrary shell execution, arbitrary Python scripts, direct workspace writes, or destructive GUI actions. Discovered build/test commands are never run by MCP. The built-in IDE agent retains its proposal-and-approval workflow for edits and commands. The MCP server is a separate stdio process. Live GUI navigation is disabled by default for external clients and can be explicitly enabled for the current session using the authenticated, view-only bridge described below; the built-in assistant uses the Qt bridge directly.

### MCP resources and prompts

External MCP clients can also read three bounded resources:

| Resource URI | Contents |
|---|---|
| `opengds://workspace/overview` | Index status, up to 200 eligible file paths, available capabilities and safety boundaries; no source contents or absolute workspace/cache path. |
| `opengds://workspace/architecture` | Current indexed architecture summary and index status. Refresh the index first or after workspace changes. |
| `opengds://workspace/validation` | Detected validation tasks and command suggestions; nothing is executed. |

Four reusable MCP prompts guide common workflows: `analyze_gdsc(path)`, `debug_project_error(error_text)`, `review_source_change(path)`, and `plan_validation(changed_paths)`. They instruct the client to call the relevant tools and distinguish evidence from heuristics. Prompt arguments are validated against workspace path rules; diagnostic text is redacted and capped before inclusion. Prompts only provide instructions—they do not execute tools by themselves.

Resources expose bounded summaries, not arbitrary file reads. All resource and prompt behavior preserves the MCP server's read-only workspace policy; the only generated compile artifact remains temporary and outside the workspace.

### Optional external MCP control of the live IDE

The stdio MCP server can optionally navigate a running OpenGDS-IDE window. In the GUI, open **Tools → Allow external MCP IDE navigation (local, view-only; this session)** and enable it for the current session. This setting is off by default and is automatically disabled when the IDE closes.

When enabled, the MCP server adds six tools:

- `ide_get_state`, `ide_get_diagnostics`, and `ide_get_debug_state` read bounded editor, Problems-panel and Godot debugger metadata.
- `ide_open_file`, `ide_go_to_line`, and `ide_focus_panel` perform allow-listed navigation and panel visibility actions.

The IPC endpoint binds only to `127.0.0.1`. A random per-session token is held in the operating-system keyring; the local discovery file contains endpoint metadata only, not the token. The client authenticates the endpoint and supplies an opaque SHA-256 workspace identifier. The IDE verifies it on the Qt thread in the same operation that performs the requested action, preventing a project switch between a preflight check and navigation. Requests are size-limited and restricted to the six view/navigation actions; the existing IDE bridge marshals GUI work onto Qt's thread and applies its workspace path, symlink and sensitive-file checks.

No file edit, delete, shell command, arbitrary Python execution, Godot debugger stepping/continue/stop, or other execution-control API is exposed through this bridge. A client must use the same OS user/keyring and have the matching project open in the IDE. If the OS keyring is unavailable, the bridge remains disabled. Install the optional server dependencies (including `keyring`) using `python -m pip install -r requirements-mcp.txt`.

## AI assistant

The AI assistant is a detachable, closable native dock with explicit Ask/Agent modes and three focus scopes: **GDScript & Godot** (default), **OpenGDS core**, and **General coding**. The selected focus constrains the files the agent can list, read, search, and propose edits for; an active editor buffer outside the selected focus is excluded.

- **Ask** is read-only. It can list, search and inspect eligible workspace text but cannot propose file edits or commands.
- **Agent** can propose file writes/deletions and command invocations. Proposals appear in the **Changes** tab and in a multi-file review workspace with a per-proposal diff/operation preview and checked selection. Nothing is applied automatically. Command proposals always show the command, working directory and a warning before execution.
- **Streaming and cancellation:** supported OpenAI-compatible and Anthropic streaming responses are appended in buffered batches rather than redrawing the entire transcript for each token. Scrolling remains under user control; cancellation closes the active provider response and can stop a native OpenGDS inspection/decompile subprocess. Pending proposals remain visible even when a later provider round fails or is cancelled.
- **Inline AI diff decorations:** open file proposals automatically activate their editor tabs; changed/removed lines are marked in the gutter and affected source lines are highlighted without modifying the editor buffer. New-file proposals open as read-only editor previews with green added-line markers and are not written to disk until accepted. Decorations update across all open editors and disappear after approval or decline.
- **Context management:** independently include the active file, current selection, a workspace file map, project instruction files (`AGENTS.md`, `README.md`, `GEMINI.md`, and `.github/copilot-instructions.md`), and optional semantic retrieval using an OpenAI-compatible `/embeddings` endpoint. Configure a separate embedding model ID in provider settings, and optionally enter a custom HTTPS embeddings endpoint when your embedding service differs from the chat provider; Claude's native Messages API is not supported for embeddings. Conversation history can be cleared from the context menu. Unsaved editor buffers are protected from being overwritten by approved disk changes.
- **OpenGDS-native agent tools:** when Focus is **OpenGDS core**, the assistant can call the IDE's internal `OpenGDSBackend` adapter, which dispatches to the unchanged `OpenGDS.py` core (or its embedded CLI entry point in a packaged build). `opengds_inspect` reads GDSC reports; `opengds_decompile` queues a source-file proposal; `opengds_compile` queues a `.gdc` build. File writes and compilation outputs still require explicit approval and source/output conflict checks. Ordinary code writing uses the same reviewed `propose_change` mechanism.

The composer includes task templates for explanation, bug fixing, safe refactoring, tests, security review, documentation, GDScript review, Godot scene debugging and OpenGDS core debugging. The **Focus** selector constrains both context and file operations; the active-file toggle and context summary make the prompt scope visible. Use **`⋯ → Configure provider and model`** to choose a provider, model, endpoint and API key.

### Free-to-start models

The first provider presets are free-to-start options for evaluation:

| Preset | Model / runtime | What is required |
|---|---|---|
| OpenRouter Free | `openrouter/free` | Your own OpenRouter account and API key; provider availability and rate limits apply.
| Gemini Free Tier | `gemini-3.8-flash` | Your own Google AI API key; free-tier availability and data policies apply.
| Groq Free Tier | `openai/gpt-oss-120b` | Your own Groq developer account and API key; model/account limits apply.
| Ollama Local | `qwen2.5-coder:7b` | Install Ollama and download the model; inference runs locally.

Free tiers are controlled by their providers, can change or be withdrawn, may have quotas, and may have data-use terms that differ from paid plans. The application does not embed or supply API keys. Review each provider's current terms before sending private source code. Tool-calling support can differ between models, so Ask/Agent capabilities depend on the selected model. In Agent mode, explicit edit requests require a reviewable tool proposal; if a model returns prose without queuing an action, the UI clearly reports that no file was modified. Non-overlapping edits made after a proposal are merged safely; overlapping edits remain blocked and require a fresh read/proposal rather than overwriting user work.

Bring-your-own-key presets are also available for OpenAI, Claude, DeepSeek, z.ai, standard OpenRouter and custom OpenAI-compatible endpoints. API usage may be billed separately by the provider. API keys are stored through the operating-system keyring: Windows Credential Manager, macOS Keychain, or Linux Secret Service. Earlier Windows DPAPI credentials are migrated to the system keyring when first accessed on the original Windows account. If a secure keyring is unavailable, persistent storage is refused; `OPENGDS_AI_API_KEY` remains available as a session-only fallback. Keys are never written to plaintext project files or application logs.

Provider transport is isolated in `ai_providers.py` (OpenAI-compatible and Anthropic wire protocols), while `ai_models.py` holds explicit model capability metadata. Unknown capabilities remain unspecified rather than inferred from model names. The agent retains responsibility for conversation/tool loops, workspace boundaries, and approval-gated actions.

Workspace access is limited to eligible text files under the open workspace. Known credential/certificate files, VCS metadata, cache folders, build output and symbolic links are excluded. File proposals are checked against the original file hash before applying to avoid overwriting changes made since the proposal. Commands are launched as an argument array (not through a shell) only after approval; an approved command may still access resources outside the workspace, so inspect it before approving.

The assistant is an approval-gated coding workflow, not a claim of full VS Code Agent parity. Interactive terminal sessions, autonomous background agents and advanced multi-agent orchestration are not implemented. Streaming depends on provider support; non-streaming compatible endpoints fall back to a completed response. Providers differ in tool-call compatibility and quotas.

## Source Control

Open **View → Panels → Source Control** or use `Ctrl+Shift+G`. If Git is not detected automatically, use **⋯ → Locate Git executable…** to select your Git installation; this path is saved for the current Windows user. The `OPENGDS_GIT_EXECUTABLE` environment variable is also supported. The dock keeps repository operations in one `⋯` overflow menu. The branch selector and compact Changes list remain visible; stage, unstage, inspect diff and discard actions are available from each changed item's context menu. Double-click opens a working-tree diff. **History / Commit Graph** shows the ASCII branch graph, commit details, changed-file list and commit patch with an optional per-file filter. Bulk stage/unstage/discard actions are in `⋯`.

The Explorer overlays three small status indicators on the existing file/folder row without replacing its icon: the first indicates staged work, the second unstaged work, and the third highlights untracked/conflict state. Folder indicators aggregate changes below that folder. Indicators clear or change after commit, stage/unstage, discard or refresh.

Commit identity is collected per repository when first needed. Every **Push** action requires a separate publish confirmation. For GitHub remotes, every push first presents an authentication choice: sign in through GitHub CLI (`gh`) or continue with already configured Git Credential Manager/SSH credentials, followed by a separate publish confirmation. GitHub CLI is optional; Git and GitHub CLI are not bundled. Other remotes use the user's configured Git Credential Manager or SSH credentials. Fetch, pull, push, remote management, branch operations, clone and repository initialization are available in the `⋯` menu.

Discard actions require a confirmation because they remove uncommitted work. Remote pushes are never triggered just by opening a repository or committing locally.


## Automated debugging & root-cause triage

The AI agent has read-only debugging helpers: `debug_analyze_error` parses pasted compiler/runtime diagnostics and maps safe workspace file/line references to bounded source excerpts; `debug_parse_stack_trace` extracts stack frames; and `debug_source_context` reads a small excerpt around a line. These tools do not execute code or change files. Analysis is heuristic: error text and excerpts are evidence, not a verified root-cause determination. Suggested tests/build commands are discovered separately and require explicit approval before execution.


## Lightweight static code review

AI tools `project_review_file` and `project_review_workspace` perform a bounded, read-only heuristic scan for dynamic evaluation/execution, shell-enabled subprocess calls, unsafe pickle loading, swallowed bare exceptions, and TODO/FIXME markers. Workspace scans are capped, respect Focus, and block credential/excluded paths and symlinks. Findings include severity, line and snippet; they may be false positives and are not a security certification. The tools do not execute commands or modify files.


## Change-aware test selection

The AI agent exposes `project_select_tests`. It reads the current Git change list (or accepts an explicit bounded list of workspace-relative paths), scans up to 1,000 bounded Python test files, and ranks likely matches using paired test filenames and source references. It recognizes pytest configuration and otherwise uses Python's standard unittest runner. Project-wide dependency, build, test configuration or CI workflow changes, missing mappings, and more than eight likely matches recommend the full suite rather than focused tests. Commands are suggestions only; each must pass through `propose_command` and receive explicit user approval. The selector is heuristic and currently targets Python `unittest`/pytest test files; it does not prove test coverage or infer arbitrary language-level dependencies.


## Live IDE diagnostics for AI

When the Qt IDE bridge is attached, Ask and Agent modes expose `ide_get_diagnostics`. It reads up to 100 structured entries from the Problems panel, returns workspace-relative file/line/column locations, and redacts named credential assignments, bearer strings, common raw API-key prefixes (OpenAI/GitHub/Google/Slack/AWS), and JWT-shaped values. It does not read raw log files or arbitrary console text. External or live diagnostics can then be paired with `debug_source_context`, symbol tracing and the existing review/validation workflow. File changes and commands remain approval-gated.


## Live Godot debugger context for AI

When the IDE bridge is attached, `ide_get_debug_state` reads the current Godot DAP connection state, up to 50 safe call-stack source locations, and up to 200 workspace breakpoints. It filters paths outside the project and sensitive locations. It intentionally does not expose local variable values or send execution-control commands. The agent can use the returned file/line references with `ide_open_file`, `ide_go_to_line` and `debug_source_context` to investigate a paused runtime session while the developer retains control of stepping, continuing and stopping execution.


### PySide6 runtime compatibility

OpenGDS-IDE currently constrains PySide6 to `>=6.7,<6.12`. Qt's PySide6 6.12.0 wheels have a documented CPython 3.10/3.11 reference-count regression in `Signal.emit()` that can terminate the process with `bool_dealloc`. Keep the upper bound until a corrected Qt for Python release is available and validated. The test suite includes a direct `sys.getrefcount(True)` regression check over repeated signal emissions on affected Python versions.


## Build native desktop packages

The same PyInstaller spec now selects the native packaging format for the host operating system:

| Host | Output | Format |
|---|---|---|
| Windows x64 | `dist/OpenGDS-IDE.exe` | Single-file GUI executable with embedded icon |
| Linux x64 | `dist/OpenGDS-IDE/` | One-folder application with the executable and bundled Qt/runtime dependencies |
| macOS | `dist/OpenGDS-IDE.app` | Native application bundle with an `Info.plist` and generated `.icns` icon |

On Windows, install 64-bit Python 3.12 and run `build_gui.bat`. On Linux or macOS, run `bash build_gui.sh`. Both scripts create an isolated build environment, install the pinned runtime requirements and PyInstaller, run the full tests, build the frozen application, and execute `tests/smoke_frozen_bundle.py`. The smoke test launches the packaged executable's real Qt main window in offscreen mode, closes it, then exercises the embedded core through compile, GDSC inspection and decompile round-trip.

The GitHub Actions matrix builds and smoke-tests all three native formats on their matching operating systems, verifies frozen GUI startup and the embedded GDSC round-trip, then uploads each verified bundle as a platform-specific Actions artifact (seven-day retention). The macOS app is currently an unsigned development bundle; Developer ID signing, notarization and installer/disk-image publishing are separate release operations. Godot remains an external runtime dependency for live engine, LSP and DAP workflows.
The unchanged `OpenGDS.py` CLI currently exposes `info`, `comp`, `dcmp`, `hexdump`, `audit`, `consts`, `disasm`, `dbg`, and `diff`. The desktop IDE adds an isolated `gdsc_compat.py` adapter: v100 (Godot 4.3–4.4) is normalized to the v101 decoder/token model for analysis and can be emitted by reversible token/header conversion; v101 (Godot 4.5+) remains native. Godot 4.0–4.2 did not emit compiled GDSC `.gdc` scripts. Legacy revisions 1–13 (Godot 1.x–3.5) are detected and routed to the optional GDRE Tools adapter using an exact engine release or commit, rather than being misread as v101. The compiler settings also expose a GDRE/custom target; enter an exact engine release or commit (for example `3.5.0`, `4.3.0`, or a commit hash) and configure `GDRE_TOOLS` or put `gdre_tools` on `PATH` to compile it. The upstream compiler performs tokenizer and token-buffer serialization; it does not implement the complete Godot compiler or semantic checker. Decompiled output cannot restore comments that were discarded from bytecode or guarantee original formatting. See the upstream [OpenGDS project](https://github.com/ABDO10DZ/OpenGDS) for core behavior and format scope.

## Godot integration

Configure a Godot editor executable in **Tools → Settings → General**, or let the IDE search `PATH` for `godot` / `godot4`.

Available integration includes:

- Launch Godot Editor with the workspace and configured LSP/DAP ports.
- Godot LSP for server completion and diagnostics (default `127.0.0.1:6005`).
- Godot DAP for breakpoints, continue/pause, step over/into/out, call stack, scopes/variables and watch expressions (default `127.0.0.1:6006`).
- Godot local runtime run/debug; source breakpoints are forwarded with Godot's `--breakpoints=source::line` syntax.
- Godot `--check-only` parse validation for current or all `.gd` files. It is a parse check, not an OpenGDS `.gdc` compiler.
- Headless project import (`--import`), PCK export (`--export-pack`), debug build (`--export-debug`) and release build (`--export-release`), using existing export presets. These are Godot engine import/export operations; OpenGDS `comp` remains the operation that writes the separate GDSC `.gdc` container.
- **Custom Godot CLI arguments** for additional engine options (conversion, doctool, benchmarking, custom headless jobs, etc.). The command is launched without a shell.
- OpenGDS core runtime debug with `--godot`, and lifecycle breakpoints with `--interrupt`. This is separate from LSP/DAP. When selecting a `.gd`, the IDE compiles an uncompressed temporary `.gdc` and passes the matching `res://` source mapping to OpenGDS. The engine owns runtime execution and stepping.

LSP/DAP require the project to be open in Godot Editor and the corresponding editor servers enabled. OpenGDS core runtime debugger also requires `project.godot`. A plain workspace can still use the OpenGDS compiler/decompiler/inspection tools.

Godot's CLI options are version/build dependent. `--check-only` is documented for use with `--script`; `--import`, export flags, `--debug`, and breakpoints are documented in the official [Godot command-line reference](https://docs.godotengine.org/en/latest/tutorials/editor/command_line_tutorial.html). The IDE's **Custom Godot CLI Arguments** entry is the escape hatch for flags not represented by a dedicated button.

## Packages and archives

- **PCK:** inspect and extract Godot PCK v2-v4, including standalone `.pck` and embedded PCK data appended to executables. Embedded scanning is not restricted to `.exe` suffixes. The parser validates directory metadata and entry bounds before extraction.
- **ZIP / APK:** list and extract ZIP-compatible packages, including APK containers.
- **Project snapshot:** make a ZIP of a project while excluding Git, Godot and IDE caches by default.

Extraction is path-traversal protected, verifies PCK entry MD5 values, uses temporary files before replacement, and enforces per-file and total extraction limits. Encrypted PCK directories cannot be listed without the authorized key; encrypted, removal and delta entries are not extracted. APK signing, rebuilding, decryption and Android package analysis are not implemented. This is a package reader/extractor, not a full Android reverse-engineering toolkit.

## Editor navigation and layout

Editor documents use movable, closable tabs with modified-state markers and a tab context menu (close, close others, close to the right, copy path and reveal in Explorer). **Ctrl+P** opens Quick Open, **Ctrl+Shift+P** opens the searchable Command Palette, and **Ctrl+G** opens Go to Line; **Ctrl+PageUp / Ctrl+PageDown** navigates tabs. The workspace uses native, movable, closable and floatable PySide6 docks around the central editor: Explorer and Source Control start on the left, Code Insight and AI Assistant on the right, and the Log / Debug Console at the bottom. Drag dock title bars to rearrange or tabify panels; drag outside the main window to create separate tool windows; drag onto the main-window docking guides to reattach them. Use the title-bar close button or **View → Panels** to hide and restore any panel. **View → Restore Default Panel Layout** returns to the standard arrangement. The full dock state—including visibility, areas, tab groups and floating-window geometry—is persisted between sessions. Editor tabs remain independently movable and closable.

## Settings

Settings are divided into General, Editor, Language Server, Debugging, Compiler and Advanced:

- theme, font, font size, tab width, autosave and interval;
- editor auto-pairs, auto-indent, completion, line numbers, breakpoint gutter and word wrap;
- OpenGDS core path and Godot executable path. From **Tools → Update OpenGDS Core…**, select either an updated `OpenGDS.py` (requires an available Python interpreter) or a standalone `opengds-cli.exe` (runs directly without Python). A packaged GUI can use an external CLI executable instead of its embedded core; the CLI executable is validated before it becomes active.
- LSP/DAP endpoints, auto-connect, remote debugger port;
- legacy runtime debugger headless/interrupt/frame callbacks, scene, source override, extra Godot args, dry-run;
- static debug context/token limits;
- GDSC compression, tokenizer tab size, overwrite, continue-on-error, output directory and optional Godot validation;
- hidden-file visibility, command timeout and log viewer record limit.

## Explorer colors and file actions

- `.gd` source: green
- `.gdc` compiled GDSC: red
- `project.godot`, `.ogds`, `.godot` metadata/cache: blue

Double-click folders to expand their tree. Right-click files/folders for create, rename, delete, reveal/copy path, compile/decompile, inspect and debugger actions.

## Detailed logging

The bottom log/debug console is a native dock and is visible by default. It supports category filtering, text search and a clear-view action. Clear-view does not delete saved logs. Logs are under `~/.opengds-ide/logs/` by default; set `OPENGDS_LOG_DIR` to override it.

- `opengds-ide.log`: GUI operations, Python/Qt errors, OpenGDS subprocess output, Godot stdout/stderr, diagnostics, LSP and DAP.
- `core.log`: raw OpenGDS core records/tracebacks. Newly appended core records are merged into the GUI log stream after commands finish.

The log files rotate at 8 MiB with up to eight backups. Categories use distinct colors: CORE, GUI, GODOT_ENGINE, GODOT_ENGINE_ERR, GODOT_DEBUG, GDSCRIPT, GDSC, PYTHON, LOGIC, LSP, DAP, BUILD, FILE, ARCHIVE and SYSTEM.

Godot output is captured when the IDE launches the engine/editor; DAP output events are recorded when attached. An unrelated engine process not launched by or connected to this IDE cannot be monitored.

## Verification

Run from the extracted project root:

```bash
python -m py_compile *.py tests/*.py
python -m unittest discover -s tests -v
bash -n launch_linux.sh
```

The included tests cover compiler/decompiler round trips, info reports, core error logs, zstandard adapter behavior, project discovery/descriptors, batch compile/decompile, LSP/DAP framing, PCK/ZIP safety and helper command construction. This build environment does not have PySide6 or a Godot executable, so an actual GUI launch, Windows launcher run, live Godot import/export, and real LSP/DAP/runtime-debug session still need a desktop smoke test.

## Known compatibility boundaries

- Native decoding is v101 in the bundled core and v100 through the IDE compatibility adapter. Legacy revisions 1–13 are recognized and delegated to GDRE Tools; direct native decoding and static token analysis for those legacy versions are not included. Encrypted `.gde` scripts are not supported.
- OpenGDS compilation is not Godot's full parser/type checker. Validate `.gd` source with Godot as a separate step.
- Decompilation reconstructs tokenized source; comments and formatting may be lost.
- Encrypted PCK directories, encrypted PCK entries, delta/removal patches, APK signature manipulation and package decryption are not supported.
- Godot integration depends on the installed engine version and export templates/presets. A configured executable does not guarantee a target export template exists.
- No local runtime smoke test was possible in the packaging environment.

## AI tools, OpenGDS Core and MCP

The built-in AI agent can use the IDE itself through a small allow-listed Qt bridge:
- Read the active workspace, active editor, cursor position and open tabs.
- Open an existing workspace-relative file.
- Navigate the active editor to a line and column.
- Show Explorer, Source Control, Code Insight, AI Assistant or Output panels.

These UI actions run on the Qt GUI thread. They are navigation/view operations only; file writes and command execution continue through the existing proposal-and-approval workflow.

### Architecture tracing and change-impact estimates

The AI can produce a static architecture inventory (`project_architecture_summary`), trace symbol names to indexed files (`project_trace_symbol`), and estimate candidate files affected by a change (`project_change_impact`). The impact estimate combines shared declarations and symbol-name matches. It is deliberately labeled heuristic: it is not a complete dependency graph, call graph, or proof of runtime impact. Refresh the index before analysis when the workspace has changed.

### Persistent project intelligence

The AI agent can build an incremental local symbol index with `project_index_refresh`, inspect its size with `project_index_status`, search declarations/references with `project_symbol_search`, and discover files sharing symbols via `project_related_files`. The index is stored in the user's OS cache (outside the workspace), persists between IDE sessions, and refreshes changed files using file metadata. It stores only symbol names, file paths, line numbers, hashes and metadata—not source contents. Indexing is bounded (5,000 files; 200 KB per file), respects assistant focus, excludes credential paths and common build/cache folders, and does not follow symlinks. Python symbols use AST; other supported languages use conservative declaration patterns, so results are navigational hints rather than a full language semantic graph.

### Git-aware development

The built-in AI agent now has two additional read-only Git tools:
- `git_status` reports the repository branch and changed workspace paths, omitting common credential files and secret directories.
- `git_diff` reads a bounded diff for one workspace-relative file against `HEAD`.

The agent can inspect existing user changes before proposing edits, then re-check the diff after the user approves changes. These tools do not stage, commit, reset, checkout, or push anything. Git operations are invoked with fixed argument arrays (no shell) and require the active workspace to be the repository root.

### Project-aware test and build discovery

The agent exposes `detect_project_tasks` in both Ask and Agent modes. It inspects known manifests and project markers to suggest supported checks for Python/unittest/pytest, npm test scripts, Rust, CMake/CTest and Godot headless editor scans. Discovery does not execute scripts or commands and does not evaluate arbitrary manifest hooks. Returned commands are fixed argument arrays; the agent must submit a selected command through `propose_command`, which remains blocked until the user approves it. The agent can then inspect the real command output and report the result; discovery alone is never reported as a passing test.

### Visible task planning

For multi-step work, the agent can create a bounded plan (up to eight steps) linked to discovered validation tasks. The plan appears in the AI panel's **Task Plan** tab with its goal, ordered steps, and execution policy. Plans are workspace-scoped and reset when the active workspace changes. Creating a plan is non-destructive; each proposed command remains a separate approval decision. The agent is instructed to inspect actual command output and report a passing check only when the approved process exits successfully.
Validation proposals may reference a plan task ID. After the user approves that command, the IDE records its actual exit code and updates the matching plan step to passed or failed; an unapproved proposal never counts as a completed check.

The normal Agent workflow remains approval-gated: file changes and test/build commands are proposals; commands run only after the user approves them. The agent must report actual test output rather than treating a proposed command as a successful test.

### OpenGDS MCP server

OpenGDS-IDE also includes an optional Model Context Protocol (MCP) server for external MCP-compatible clients. Install it separately:

```bash
python -m pip install -r requirements-mcp.txt
python mcp_server.py --workspace /absolute/path/to/project
```

An MCP client can launch that command over stdio. Example client configuration:

```json
{
  "mcpServers": {
    "opengds": {
      "command": "python",
      "args": [
        "/absolute/path/OpenGDS-IDE/mcp_server.py",
        "--workspace",
        "/absolute/path/to/project"
      ]
    }
  }
}
```

The MCP server exposes the six core/file tools `list_project_files`, `read_project_file`, `search_project_text`, `inspect_gdsc`, `decompile_preview`, and `compile_check`, plus the same static project-intelligence helpers available to the built-in agent:

- **Persistent symbol index:** `refresh_project_index`, `project_index_status`, `search_project_symbols`, `summarize_project_architecture`, `trace_project_symbol`, `related_project_files`, and `estimate_change_impact`. It shares the OS-cache index format with the IDE and stores symbol names, kinds, paths, line numbers, hashes and metadata—not source text.
- **Static review:** `review_source_file` and bounded `review_workspace`, with common credential/token patterns redacted from returned snippets.
- **Debugging:** `analyze_project_error` parses pasted diagnostics/stack traces, returns only validated workspace-relative source locations and bounded excerpts, redacts common secrets, and omits external paths.
- **Validation planning:** `discover_validation_tasks` identifies supported project tasks without executing them; `select_relevant_tests` ranks likely Python tests from an explicit bounded list of changed paths. Both return suggestions only.

The MCP server calls the same `OpenGDSBackend` adapter used by the desktop IDE. Decompile returns an in-memory preview; compile validation writes only to a temporary directory and returns the artifact hash. Neither operation changes workspace files. The symbol index is stored in the OS user cache outside the workspace, and index refresh is bounded to 5,000 files and 200 KB per file. Static review is limited to 100 files and 200 findings per request; error text is limited to 100 KB.

MCP intentionally does not expose arbitrary shell execution, arbitrary Python scripts, direct workspace writes, or destructive GUI actions. Discovered build/test commands are never run by MCP. The built-in IDE agent retains its proposal-and-approval workflow for edits and commands. The MCP server is a separate stdio process. Live GUI navigation is disabled by default for external clients and can be explicitly enabled for the current session using the authenticated, view-only bridge described below; the built-in assistant uses the Qt bridge directly.

### MCP resources and prompts

External MCP clients can also read three bounded resources:

| Resource URI | Contents |
|---|---|
| `opengds://workspace/overview` | Index status, up to 200 eligible file paths, available capabilities and safety boundaries; no source contents or absolute workspace/cache path. |
| `opengds://workspace/architecture` | Current indexed architecture summary and index status. Refresh the index first or after workspace changes. |
| `opengds://workspace/validation` | Detected validation tasks and command suggestions; nothing is executed. |

Four reusable MCP prompts guide common workflows: `analyze_gdsc(path)`, `debug_project_error(error_text)`, `review_source_change(path)`, and `plan_validation(changed_paths)`. They instruct the client to call the relevant tools and distinguish evidence from heuristics. Prompt arguments are validated against workspace path rules; diagnostic text is redacted and capped before inclusion. Prompts only provide instructions—they do not execute tools by themselves.

Resources expose bounded summaries, not arbitrary file reads. All resource and prompt behavior preserves the MCP server's read-only workspace policy; the only generated compile artifact remains temporary and outside the workspace.

### Optional external MCP control of the live IDE

The stdio MCP server can optionally navigate a running OpenGDS-IDE window. In the GUI, open **Tools → Allow external MCP IDE navigation (local, view-only; this session)** and enable it for the current session. This setting is off by default and is automatically disabled when the IDE closes.

When enabled, the MCP server adds six tools:

- `ide_get_state`, `ide_get_diagnostics`, and `ide_get_debug_state` read bounded editor, Problems-panel and Godot debugger metadata.
- `ide_open_file`, `ide_go_to_line`, and `ide_focus_panel` perform allow-listed navigation and panel visibility actions.

The IPC endpoint binds only to `127.0.0.1`. A random per-session token is held in the operating-system keyring; the local discovery file contains endpoint metadata only, not the token. The client authenticates the endpoint and supplies an opaque SHA-256 workspace identifier. The IDE verifies it on the Qt thread in the same operation that performs the requested action, preventing a project switch between a preflight check and navigation. Requests are size-limited and restricted to the six view/navigation actions; the existing IDE bridge marshals GUI work onto Qt's thread and applies its workspace path, symlink and sensitive-file checks.

No file edit, delete, shell command, arbitrary Python execution, Godot debugger stepping/continue/stop, or other execution-control API is exposed through this bridge. A client must use the same OS user/keyring and have the matching project open in the IDE. If the OS keyring is unavailable, the bridge remains disabled. Install the optional server dependencies (including `keyring`) using `python -m pip install -r requirements-mcp.txt`.

## AI assistant

The AI assistant is a detachable, closable native dock with explicit Ask/Agent modes and three focus scopes: **GDScript & Godot** (default), **OpenGDS core**, and **General coding**. The selected focus constrains the files the agent can list, read, search, and propose edits for; an active editor buffer outside the selected focus is excluded.

- **Ask** is read-only. It can list, search and inspect eligible workspace text but cannot propose file edits or commands.
- **Agent** can propose file writes/deletions and command invocations. Proposals appear in the **Changes** tab and in a multi-file review workspace with a per-proposal diff/operation preview and checked selection. Nothing is applied automatically. Command proposals always show the command, working directory and a warning before execution.
- **Streaming and cancellation:** supported OpenAI-compatible and Anthropic streaming responses are appended in buffered batches rather than redrawing the entire transcript for each token. Scrolling remains under user control; cancellation closes the active provider response and can stop a native OpenGDS inspection/decompile subprocess. Pending proposals remain visible even when a later provider round fails or is cancelled.
- **Inline AI diff decorations:** open file proposals automatically activate their editor tabs; changed/removed lines are marked in the gutter and affected source lines are highlighted without modifying the editor buffer. New-file proposals open as read-only editor previews with green added-line markers and are not written to disk until accepted. Decorations update across all open editors and disappear after approval or decline.
- **Context management:** independently include the active file, current selection, a workspace file map, project instruction files (`AGENTS.md`, `README.md`, `GEMINI.md`, and `.github/copilot-instructions.md`), and optional semantic retrieval using an OpenAI-compatible `/embeddings` endpoint. Configure a separate embedding model ID in provider settings, and optionally enter a custom HTTPS embeddings endpoint when your embedding service differs from the chat provider; Claude's native Messages API is not supported for embeddings. Conversation history can be cleared from the context menu. Unsaved editor buffers are protected from being overwritten by approved disk changes.
- **OpenGDS-native agent tools:** when Focus is **OpenGDS core**, the assistant can call the IDE's internal `OpenGDSBackend` adapter, which dispatches to the unchanged `OpenGDS.py` core (or its embedded CLI entry point in a packaged build). `opengds_inspect` reads GDSC reports; `opengds_decompile` queues a source-file proposal; `opengds_compile` queues a `.gdc` build. File writes and compilation outputs still require explicit approval and source/output conflict checks. Ordinary code writing uses the same reviewed `propose_change` mechanism.

The composer includes task templates for explanation, bug fixing, safe refactoring, tests, security review, documentation, GDScript review, Godot scene debugging and OpenGDS core debugging. The **Focus** selector constrains both context and file operations; the active-file toggle and context summary make the prompt scope visible. Use **`⋯ → Configure provider and model`** to choose a provider, model, endpoint and API key.

### Free-to-start models

The first provider presets are free-to-start options for evaluation:

| Preset | Model / runtime | What is required |
|---|---|---|
| OpenRouter Free | `openrouter/free` | Your own OpenRouter account and API key; provider availability and rate limits apply.
| Gemini Free Tier | `gemini-3.8-flash` | Your own Google AI API key; free-tier availability and data policies apply.
| Groq Free Tier | `openai/gpt-oss-120b` | Your own Groq developer account and API key; model/account limits apply.
| Ollama Local | `qwen2.5-coder:7b` | Install Ollama and download the model; inference runs locally.

Free tiers are controlled by their providers, can change or be withdrawn, may have quotas, and may have data-use terms that differ from paid plans. The application does not embed or supply API keys. Review each provider's current terms before sending private source code. Tool-calling support can differ between models, so Ask/Agent capabilities depend on the selected model. In Agent mode, explicit edit requests require a reviewable tool proposal; if a model returns prose without queuing an action, the UI clearly reports that no file was modified. Non-overlapping edits made after a proposal are merged safely; overlapping edits remain blocked and require a fresh read/proposal rather than overwriting user work.

Bring-your-own-key presets are also available for OpenAI, Claude, DeepSeek, z.ai, standard OpenRouter and custom OpenAI-compatible endpoints. API usage may be billed separately by the provider. API keys are stored through the operating-system keyring: Windows Credential Manager, macOS Keychain, or Linux Secret Service. Earlier Windows DPAPI credentials are migrated to the system keyring when first accessed on the original Windows account. If a secure keyring is unavailable, persistent storage is refused; `OPENGDS_AI_API_KEY` remains available as a session-only fallback. Keys are never written to plaintext project files or application logs.

Provider transport is isolated in `ai_providers.py` (OpenAI-compatible and Anthropic wire protocols), while `ai_models.py` holds explicit model capability metadata. Unknown capabilities remain unspecified rather than inferred from model names. The agent retains responsibility for conversation/tool loops, workspace boundaries, and approval-gated actions.

Workspace access is limited to eligible text files under the open workspace. Known credential/certificate files, VCS metadata, cache folders, build output and symbolic links are excluded. File proposals are checked against the original file hash before applying to avoid overwriting changes made since the proposal. Commands are launched as an argument array (not through a shell) only after approval; an approved command may still access resources outside the workspace, so inspect it before approving.

The assistant is an approval-gated coding workflow, not a claim of full VS Code Agent parity. Interactive terminal sessions, autonomous background agents and advanced multi-agent orchestration are not implemented. Streaming depends on provider support; non-streaming compatible endpoints fall back to a completed response. Providers differ in tool-call compatibility and quotas.

## Source Control

Open **View → Panels → Source Control** or use `Ctrl+Shift+G`. If Git is not detected automatically, use **⋯ → Locate Git executable…** to select your Git installation; this path is saved for the current Windows user. The `OPENGDS_GIT_EXECUTABLE` environment variable is also supported. The dock keeps repository operations in one `⋯` overflow menu. The branch selector and compact Changes list remain visible; stage, unstage, inspect diff and discard actions are available from each changed item's context menu. Double-click opens a working-tree diff. **History / Commit Graph** shows the ASCII branch graph, commit details, changed-file list and commit patch with an optional per-file filter. Bulk stage/unstage/discard actions are in `⋯`.

The Explorer overlays three small status indicators on the existing file/folder row without replacing its icon: the first indicates staged work, the second unstaged work, and the third highlights untracked/conflict state. Folder indicators aggregate changes below that folder. Indicators clear or change after commit, stage/unstage, discard or refresh.

Commit identity is collected per repository when first needed. Every **Push** action requires a separate publish confirmation. For GitHub remotes, every push first presents an authentication choice: sign in through GitHub CLI (`gh`) or continue with already configured Git Credential Manager/SSH credentials, followed by a separate publish confirmation. GitHub CLI is optional; Git and GitHub CLI are not bundled. Other remotes use the user's configured Git Credential Manager or SSH credentials. Fetch, pull, push, remote management, branch operations, clone and repository initialization are available in the `⋯` menu.

Discard actions require a confirmation because they remove uncommitted work. Remote pushes are never triggered just by opening a repository or committing locally.


## Automated debugging & root-cause triage

The AI agent has read-only debugging helpers: `debug_analyze_error` parses pasted compiler/runtime diagnostics and maps safe workspace file/line references to bounded source excerpts; `debug_parse_stack_trace` extracts stack frames; and `debug_source_context` reads a small excerpt around a line. These tools do not execute code or change files. Analysis is heuristic: error text and excerpts are evidence, not a verified root-cause determination. Suggested tests/build commands are discovered separately and require explicit approval before execution.


## Lightweight static code review

AI tools `project_review_file` and `project_review_workspace` perform a bounded, read-only heuristic scan for dynamic evaluation/execution, shell-enabled subprocess calls, unsafe pickle loading, swallowed bare exceptions, and TODO/FIXME markers. Workspace scans are capped, respect Focus, and block credential/excluded paths and symlinks. Findings include severity, line and snippet; they may be false positives and are not a security certification. The tools do not execute commands or modify files.


## Change-aware test selection

The AI agent exposes `project_select_tests`. It reads the current Git change list (or accepts an explicit bounded list of workspace-relative paths), scans up to 1,000 bounded Python test files, and ranks likely matches using paired test filenames and source references. It recognizes pytest configuration and otherwise uses Python's standard unittest runner. Project-wide dependency, build, test configuration or CI workflow changes, missing mappings, and more than eight likely matches recommend the full suite rather than focused tests. Commands are suggestions only; each must pass through `propose_command` and receive explicit user approval. The selector is heuristic and currently targets Python `unittest`/pytest test files; it does not prove test coverage or infer arbitrary language-level dependencies.


## Live IDE diagnostics for AI

When the Qt IDE bridge is attached, Ask and Agent modes expose `ide_get_diagnostics`. It reads up to 100 structured entries from the Problems panel, returns workspace-relative file/line/column locations, and redacts named credential assignments, bearer strings, common raw API-key prefixes (OpenAI/GitHub/Google/Slack/AWS), and JWT-shaped values. It does not read raw log files or arbitrary console text. External or live diagnostics can then be paired with `debug_source_context`, symbol tracing and the existing review/validation workflow. File changes and commands remain approval-gated.


## Live Godot debugger context for AI

When the IDE bridge is attached, `ide_get_debug_state` reads the current Godot DAP connection state, up to 50 safe call-stack source locations, and up to 200 workspace breakpoints. It filters paths outside the project and sensitive locations. It intentionally does not expose local variable values or send execution-control commands. The agent can use the returned file/line references with `ide_open_file`, `ide_go_to_line` and `debug_source_context` to investigate a paused runtime session while the developer retains control of stepping, continuing and stopping execution.


### PySide6 runtime compatibility

OpenGDS-IDE currently constrains PySide6 to `>=6.7,<6.12`. Qt's PySide6 6.12.0 wheels have a documented CPython 3.10/3.11 reference-count regression in `Signal.emit()` that can terminate the process with `bool_dealloc`. Keep the upper bound until a corrected Qt for Python release is available and validated. The test suite includes a direct `sys.getrefcount(True)` regression check over repeated signal emissions on affected Python versions.


## Build native desktop packages

The same PyInstaller spec now selects the native packaging format for the host operating system:

| Host | Output | Format |
|---|---|---|
| Windows x64 | `dist/OpenGDS-IDE.exe` | Single-file GUI executable with embedded icon |
| Linux x64 | `dist/OpenGDS-IDE/` | One-folder application with the executable and bundled Qt/runtime dependencies |
| macOS | `dist/OpenGDS-IDE.app` | Native application bundle with an `Info.plist` and generated `.icns` icon |

On Windows, install 64-bit Python 3.12 and run `build_gui.bat`. On Linux or macOS, run `bash build_gui.sh`. Both scripts create an isolated build environment, install the pinned runtime requirements and PyInstaller, run the full tests, build the frozen application, and execute `tests/smoke_frozen_bundle.py`. The smoke test launches the packaged executable's real Qt main window in offscreen mode, closes it, then exercises the embedded core through compile, GDSC inspection and decompile round-trip.

The GitHub Actions matrix builds and smoke-tests all three native formats on their matching operating systems, verifies frozen GUI startup and the embedded GDSC round-trip, then uploads each verified bundle as a platform-specific Actions artifact (seven-day retention). The macOS app is currently an unsigned development bundle; Developer ID signing, notarization and installer/disk-image publishing are separate release operations. Godot remains an external runtime dependency for live engine, LSP and DAP workflows.
