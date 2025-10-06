# EdgeViewer

EdgeViewer is a compact toolkit for experimenting with real-time edge detection across two targets: an Android app that uses native code and a lightweight web viewer implemented in TypeScript.

Core aspects
- Android app (Kotlin) with native image processing in C++.
- Native build using CMake so you can integrate your own OpenCV configuration.
- Simple Web viewer (TypeScript + HTML) useful for quick visualization and testing.

Repository layout
- `app/` — Android application source (Kotlin)
- `jni/` — Native C++ code and `CMakeLists.txt`
- `gl/` — OpenGL helper and shader sources
- `web/` — TypeScript viewer and `index.html`

Getting started
1. Install the Android SDK, NDK, and a suitable OpenCV installation for native builds.
2. Open the project in your IDE (Android Studio or VS Code).
3. Build the native library with CMake (ensure CMake can find OpenCV on your system).
4. Build and install the Android app on a device.

Web viewer (quick)
1. Install Node.js and TypeScript if you don't already have them: `npm install -g typescript`.
2. Open a terminal in `web/` and run `tsc` to compile TypeScript to JavaScript.
3. Open `web/index.html` in your browser to view the sample frame and renderer.

Notes
- This repo purposely uses CMake for native builds so you can configure OpenCV locally.
- Remove or rotate any sensitive files (keystores, API keys) before sharing publicly.

If you'd like, I can help polish the README more (add screenshots, running examples, or a small quickstart), or create a clean commit history and push to GitHub with modular commits.
