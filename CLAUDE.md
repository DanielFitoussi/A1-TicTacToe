# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project

Assignment 1, Mobile Application Development (681180): two-player Tic Tac Toe on one device, in Jetpack Compose. `llms.txt` is the full brief; read it before planning work. The brief wins over this file and the code, except where noted here as a later instruction from class.

## Commands

PowerShell, from the repo root (in Bash use `./gradlew`).

```powershell
.\gradlew.bat assembleDebug               # build (must pass for submission)
.\gradlew.bat installDebug                # install on a device or emulator
.\gradlew.bat lintDebug                   # Android lint
.\gradlew.bat testDebugUnitTest           # JVM unit tests (app/src/test)
.\gradlew.bat connectedDebugAndroidTest   # instrumented tests, needs a device

# single unit test (class or class.method)
.\gradlew.bat testDebugUnitTest --tests "com.danielfitoussi.tictactoe.ExampleUnitTest.addition_isCorrect"

# single instrumented test class (keep the quotes)
.\gradlew.bat connectedDebugAndroidTest "-Pandroid.testInstrumentationRunnerArguments.class=com.danielfitoussi.tictactoe.ExampleInstrumentedTest"
```

## Architecture and build

- One module (`:app`), one activity. `MainActivity.setContent` wraps a `Scaffold` in `TicTacToeTheme`; screens apply its `innerPadding`.
- `res/values/themes.xml` only themes the window before Compose draws. UI styling belongs in the Compose theme.
- AGP 9 has built-in Kotlin support: do not add `org.jetbrains.kotlin.android`.
- Versions live in `gradle/libs.versions.toml`; Compose library versions come from the BOM.

## Stack and state

- Kotlin, Jetpack Compose and Material 3 only. No XML layouts, Views or Fragments.
- State uses `remember` / `rememberSaveable` with state hoisting. No ViewModel.
- Rotation must not reset the board. `rememberSaveable` holds only simple values (a String or Ints), never objects, and no `Saver`. Do not use `android:configChanges` or lock orientation.
- Derive turn and winner from the board; never store them.
- The UI reads the board only through functions in Game.kt (never `board[i]` or a character like '-'); add a function there if one is missing.
- Kotlin: prefer `val` over `var`; never use `!!`.

## UI rules (lecture 4)

- Material 3 components only.
- Colors only from `MaterialTheme.colorScheme`; hex colors only in `ui/theme/Color.kt`. Dynamic color is off.
- Set every Material 3 color role in both the light and dark schemes; a role left out falls back to the default purple.
- Spacing scale: `xs` 4, `s` 8, `m` 12, `l` 16, `xl` 24, `xxl` 32 dp. Define it once in `ui/theme` with a `CompositionLocal`, read it as `MaterialTheme.spacing.l`, and use the names, never the numbers.
- `dp` for sizes, `sp` for text. No fixed height on text.
- Every user-facing string is in `values/strings.xml`, with a Hebrew translation in `values-iw` (not `values-he`: the runtime looks up the legacy code `iw`, so `values-he` shows English on a Hebrew device, and the Android Studio preview hides this).
- Modifier order: size, then clickable, then padding.
- `start` / `end`, never `left` / `right`.
- The game board is always left to right, in every language, because it stands for a physical board: wrap `Board` in `CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr)`. Text and buttons follow the language.
- Touch targets at least 48dp.
- Every component has previews: light, dark, Hebrew, font scale 200%, landscape.
- `verticalScroll` is not a fix for layout that does not fit. The status, the whole board and the main button must fit on screen without scrolling in portrait and landscape on a phone: give the board the space left after the other items, keep the cells square, and check the landscape and 200% font previews before calling a screen done.
- Every preview wraps its content in `TicTacToeTheme` and a `Surface`, so the background and text colors follow the theme (dark previews otherwise show white behind black text).

## Workflow

- `SPEC.md` is committed before the first app code. Until it is, do not write app code.
- Do not commit, push or tag unless asked.
- Do not add dependencies or change versions without asking.
- Do not add anything outside the approved plan. If it seems needed, stop and ask first.
- The students must be able to explain every line without the agent: keep code simple and class-level, add nothing beyond the brief and `SPEC.md`, and explain each change.
- `REVIEW_LOG.md` needs at least 4 entries (said in class; the brief says 3). When your output turns out wrong, remind the user to log it with five fields: what was created, why it is wrong, how it was noticed, the fix, the rule added to this file. Add that rule here.
- Never commit secrets (`google-services.json`, signing keys).
