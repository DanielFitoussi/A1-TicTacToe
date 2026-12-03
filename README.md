# Tic Tac Toe

A two-player Tic Tac Toe game for one Android device, built with Jetpack Compose and Material 3 (Assignment 1, Mobile Application Development 681180).

Demo recording: https://drive.google.com/file/d/1nZVHz2tRNf9n7u0R1ySGvEC_Gk-_xU6n/view?usp=sharing

## How to run

- Open the project in Android Studio, pick an emulator or a device, and press Run.
- Or, with an emulator running, from the repo root in PowerShell:

  ```powershell
  .\gradlew.bat installDebug
  ```

## How to run the unit tests

```powershell
.\gradlew.bat testDebugUnitTest
```

## Tools and versions

- Android Studio Rabbit 2 (2026.2.2)
- minSdk 26, targetSdk 37 (compileSdk 37)
- Kotlin 2.2.10
- Compose BOM 2026.02.01
- Android Gradle Plugin 9.5.3, Gradle 9.6.0

## Project files

- `SPEC.md`: what the app does, its requirements, what is out of scope, and the "done when" checklist.
- `CLAUDE.md`: the rules given to the agent for this project (stack, state, UI rules, workflow).
- `REVIEW_LOG.md`: the cases where the agent's output was wrong, how each was noticed, the fix, and the rule added to `CLAUDE.md`.
