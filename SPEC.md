# SPEC: Tic Tac Toe

## Goal
A two-player Tic Tac Toe game on one Android device, built with Jetpack Compose and Material 3.

## Users
Two people sharing one phone. Player 1 is X, player 2 is O. They may use dark mode, Hebrew (right-to-left) or a large font size.

## Requirements
1. A 3x3 board. Tapping an empty cell places the current player's mark.
2. X always plays first, then the players alternate.
3. The screen always shows whose turn it is.
4. A cell that already has a mark cannot be changed.
5. When a player gets three in a row, a column or a diagonal, the game ends and the screen shows "X wins" or "O wins".
6. When the board is full with no winner, the game ends and the screen shows a draw.
7. After the game ends, the board stops accepting taps and a **Play again** button appears. It clears the board and X starts again.
8. Rotating the device mid-game does not reset the board.
9. All text comes from string resources, in English and Hebrew.
10. Colors come from the Material theme, and spacing from the spacing scale.
11. Touch targets are at least 48dp.

## Out of scope
Playing against the computer, online play, scores across games, undo, animations, sound, saving the game after the app is closed, board sizes other than 3x3.

## Done when
- [ ] `.\gradlew.bat assembleDebug` passes.
- [ ] Play a game to the end: X wins, O wins and a draw each show the right result, and Play again starts a fresh board.
- [ ] Rotate the device mid-game: the board and the turn stay the same.
- [ ] Rotate the device after the game ends: the result and the Play again button stay.
- [ ] Dark mode: the screen stays readable and uses theme colors.
- [ ] Hebrew: all text is translated and the layout mirrors correctly.
- [ ] Font size 200%: nothing is cut off or overlapping, and every button is still tappable.
