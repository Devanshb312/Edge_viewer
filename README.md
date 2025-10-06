# EdgeViewer - Starter Project (Kotlin, CMake-only OpenCV, Plain TS)

This is a starter template for the Real-Time Edge Detection Viewer assessment.
Language choices:
1. Android: Kotlin
2. OpenCV: CMake configuration only (no prebuilt binaries included)
3. Web: Plain TypeScript + HTML

Project structure:
- app/: Android Kotlin code
- jni/: C++ native code + CMakeLists.txt
- gl/: OpenGL renderer and shaders
- web/: TypeScript viewer

**How to use**
1. Install Android SDK & NDK, OpenCV on your system.
2. Open this folder in VS Code.
3. Build the native library using CMake (configure to find OpenCV).
4. Compile and install the Android app on a physical device.
5. In `web/`, run `tsc` to compile TypeScript to JavaScript.

See comments in files for implementation notes.

Sharing / assignment note
-------------------------
You may share this project on GitHub if:
- This is your original work or you have permission from the author(s).
- The repository contains no secrets (API keys, keystores, credentials) and you have removed or rotated any sensitive items.
If this is for an assignment, check your course rules or ask the instructor before publishing.

Quick run (web viewer)
----------------------
1. Install Node.js and TypeScript (`npm install -g typescript`).
2. From the `web/` folder run `tsc` to produce `main.js` and open `index.html` in a browser.

If you want, follow the companion steps in this repo to create a clean commit history before pushing to GitHub.
