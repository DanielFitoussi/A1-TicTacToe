# REVIEW_LOG

Assignment 1, Tic Tac Toe. Each entry records a case where the agent's output was wrong, how I noticed it, how it was fixed, and the rule added to CLAUDE.md.

## 1. Saver allowed in the state rule
- What was created: while writing CLAUDE.md, the agent's draft state rule allowed rememberSaveable with "saveable types or a Saver".
- Why it is wrong: Saver was not taught in class. The board must be kept as simple values only (a String or Ints), and turn and winner must be derived from the board.
- How it was noticed: I read the plan in plan mode before approving the file.
- The fix: I asked the agent to change the rule before the file was created.
- Rule added to CLAUDE.md: "rememberSaveable holds only simple values (a String or Ints), never objects, and no Saver. Derive turn and winner from the board; never store them."

## 2. Color roles missing from the theme plan
- What was created: the first theme plan set only some Material 3 color roles (primary, secondary, background, surface, error).
- Why it is wrong: roles left out, like tertiary and the surfaceContainer roles, fall back to the default purple, so the template colors would still show in components.
- How it was noticed: I read the plan in plan mode before approving it.
- The fix: I asked the agent to set every role in both schemes before writing the code.
- Rule added to CLAUDE.md: "Set every Material 3 color role in both the light and dark schemes; a role left out falls back to the default purple."

## 3. UI reading board characters
- What was created: the first GameScreen plan had `Cell` check `board[index] == '-'` to decide the mark and whether the cell is enabled.
- Why it is wrong: the UI then depends on how the board is encoded ('X', 'O', '-'). If the encoding changes, the screen breaks. The logic belongs in Game.kt, and the UI should only ask it.
- How it was noticed: I read the plan in plan mode before approving it.
- The fix: I asked the agent to add `cellOwner(board, index): Player?` to Game.kt, with a unit test, and use it in `Cell`.
- Rule added to CLAUDE.md: "The UI reads the board only through functions in Game.kt (never `board[i]` or a character like '-'); add a function there if one is missing."

## 4. Previews without a Surface
- What was created: the two GameScreen previews, which called `GameScreen` inside `TicTacToeTheme` only.
- Why it is wrong: GameScreen draws no background, so the preview paints white behind it. In the Dark preview the status text is black on white and does not follow the theme.
- How it was noticed: I looked at the Dark preview.
- The fix: I asked the agent to wrap the GameScreen call in each preview in a `Surface` inside `TicTacToeTheme`, without changing GameScreen.
- Rule added to CLAUDE.md: "Every preview wraps its content in `TicTacToeTheme` and a `Surface`."

## 5. Change outside the approved plan
- What was created: `widthIn(max = 400.dp)` on the board in GameScreen.kt, which was not in the approved plan.
- Why it is wrong: CLAUDE.md says to add nothing beyond the brief and SPEC.md, and I must be able to explain every line. The agent decided on its own that the board needed a width limit. It works on the tablet preview, so the code stays, but it should have been asked about first.
- How it was noticed: I read the diff.
- The fix: I kept the code and logged it here.
- Rule added to CLAUDE.md: "Do not add anything outside the approved plan. If it seems needed, stop and ask first."

## 6. Scrolling used to hide a layout that does not fit
- What was created: the step 8 plan for GameScreen said that `verticalScroll` means nothing is cut off in landscape.
- Why it is wrong: scrolling only makes the overflow reachable. In landscape the board (as wide as the screen, up to 400dp, with square cells) is taller than the screen, so the bottom row and the Play again button are hidden until the player scrolls.
- How it was noticed: I rotated the emulator to landscape.
- The fix: remove `verticalScroll` and give the board the space left after the status and the button (`weight(1f, fill = false)` with `aspectRatio(1f, matchHeightConstraintsFirst = true)`), keeping `widthIn(max = 400.dp)` and the square cells. `fillMaxWidth()` was dropped from the board because it fixed the width and stopped the board from shrinking to the height. A landscape line was added to `@ThemePreviews`.
- Rule added to CLAUDE.md: "`verticalScroll` is not a fix for layout that does not fit. The status, the whole board and the main button must fit on screen without scrolling in portrait and landscape on a phone: give the board the space left after the other items, keep the cells square, and check the landscape and 200% font previews before calling a screen done."

## 7. Hebrew strings in values-he showed English on a Hebrew device
- What was created: `res/values-he/strings.xml` with the Hebrew translation, following the `values-he` name in CLAUDE.md (from the lecture 4 notes).
- Why it is wrong: the Android runtime looks up Hebrew resources under the legacy code `iw`, so a `values-he` folder is never matched. The app showed English on an emulator set to Hebrew (Israel). The Android Studio Hebrew preview still showed Hebrew, so it hid the problem. Lint also passed.
- How it was noticed: I ran the app on the emulator with the system language set to Hebrew and saw English text. The agent then used adb and aapt2: the APK had our strings only under `he`, while the libraries' strings were under `iw`, and the label for `iw` resolved to English.
- The fix: rename the folder to `values-iw` (same file contents), reinstall, and check on the emulator that the status and the Play again button show Hebrew.
- Rule added to CLAUDE.md: "Every user-facing string is in `values/strings.xml`, with a Hebrew translation in `values-iw` (not `values-he`: the runtime looks up the legacy code `iw`, so `values-he` shows English on a Hebrew device, and the Android Studio preview hides this)."
