# ⚡ Termux LITE

Lightweight, drop-in `com.termux` terminal emulator (`arm64-v8a`) built with **Jetpack Compose**, a zero-bloat VT terminal engine, and a native C/Rust core.

### ✨ Features & Highlights
- 🪶 **Lightweight (~3.6 MB Release APK):** Zero-dependency Kotlin UI + Java terminal engine + C/Rust JNI core (`219` unit tests).
- 🚀 **100% Jetpack Compose:** Pure declarative Kotlin UI with zero XML view hierarchies for fast startup and low memory usage.
- 📂 **Session CWD Inheritance:** Opening a new session from the drawer, top bar, shortcut, or notification starts in the active session's current directory (`/proc/<pid>/cwd`), matching official F-Droid Termux.
- 🖥️ **Modern VT Capabilities:**
  - **Synchronized Output (`DECSET 2026` + `DECRQM`):** Flicker-free atomic TUI redraws with a `200 ms` safety timeout for `neovim`, `tmux`, `helix`, and modern CLI tools.
  - **`XTVERSION` (`CSI > q` / `CSI > 0 q`):** Responds with `DCS >|TermuxLite <version> ST` so `neovim` and `tmux` auto-detect terminal capabilities.
  - **Fast Text & Rendering:** `64 KB` PTY buffer, `DECSET 1003` mouse tracking, Regional Indicator flag emoji clustering, margin-trimmed multi-line copy, optional `Copy 1-line`, and instant zero-prompt paste.
- 🔗 **Smart Link Tap:** Tap any URL type — `https`, `x.com`/`twitter.com` status (full tweet id), Markdown `[text](url)`, `(https://…)`, `<url>`, `www.`, `magnet:`, or `ssh://` — including links split across wrapped rows. Tapping the label text opens the href behind it.
- ⌨️ **Power Keyboard & Service Controls:** Hardware shortcuts (`Ctrl+Alt+C/N/P/V/K/M/1–8/+/-`), optional **Volume Up as Ctrl** toggle, notification wake lock, and `termux-wake-lock` / `termux-wake-unlock` compatibility.
- 🔤 **Live Terminal Fonts & Themes:** JetBrains Mono (no ligatures) by default plus Intel One Mono, Hack, Inconsolata, Fira Mono, Source Code Pro, Ubuntu Mono, IBM Plex Mono, and system mono — plus instant live theme switching and full `mdpi`–`xxxhdpi` + adaptive launcher icons.

---

### 📊 Real-Time SLOC Breakdown

<!-- SLOC_START -->
| Language | Files | Code (SLOC) | Comments | Blanks | Total Lines | % of Code |
| :--- | :---: | :---: | :---: | :---: | :---: | :---: |
| **Java** | 43 | 8,491 | 1,798 | 1,369 | 11,658 | 57.8% |
| **Kotlin** | 34 | 4,928 | 145 | 449 | 5,522 | 33.5% |
| **Rust** | 4 | 500 | 5 | 70 | 575 | 3.4% |
| **Python** | 2 | 238 | 12 | 39 | 289 | 1.6% |
| **C/C++** | 1 | 188 | 6 | 24 | 218 | 1.3% |
| **XML** | 9 | 155 | 1 | 10 | 166 | 1.1% |
| **Gradle (Groovy/Kotlin)** | 3 | 116 | 7 | 18 | 141 | 0.8% |
| **Shell** | 1 | 27 | 6 | 13 | 46 | 0.2% |
| **Properties** | 2 | 20 | 0 | 2 | 22 | 0.1% |
| **Proguard** | 1 | 19 | 0 | 3 | 22 | 0.1% |
| **TOML** | 1 | 18 | 0 | 3 | 21 | 0.1% |
| **Total** | **101** | **14,700** | **1,980** | **2,000** | **18,680** | **100%** |
<!-- SLOC_END -->

---

## 📜 License

- [GNU General Public License v3.0](LICENSE)

