package com.danielfitoussi.tictactoe.game

// The board is a String of 9 characters ('X', 'O' or '-'), read row by row:
// index 0 1 2 is the top row, 3 4 5 the middle row, 6 7 8 the bottom row.
const val EMPTY_BOARD = "---------"

private const val EMPTY_CELL = '-'

enum class Player { X, O }

// The two conversions between a Player and its character on the board, written out
// so that renaming the enum entries can never change what is stored in the board.
private fun markOf(player: Player): Char = when (player) {
    Player.X -> 'X'
    Player.O -> 'O'
}

private fun playerOf(mark: Char): Player? = when (mark) {
    'X' -> Player.X
    'O' -> Player.O
    else -> null
}

sealed interface GameResult {
    data object InProgress : GameResult
    data class Win(val player: Player) : GameResult
    data object Draw : GameResult
}

// The 8 ways to win: 3 rows, 3 columns, 2 diagonals (as cell indexes).
private val winningLines = listOf(
    listOf(0, 1, 2), listOf(3, 4, 5), listOf(6, 7, 8),
    listOf(0, 3, 6), listOf(1, 4, 7), listOf(2, 5, 8),
    listOf(0, 4, 8), listOf(2, 4, 6),
)

// X plays first, so if both players have the same number of marks it is X's turn.
fun currentPlayer(board: String): Player {
    val xCount = board.count { it == markOf(Player.X) }
    val oCount = board.count { it == markOf(Player.O) }
    return if (xCount == oCount) Player.X else Player.O
}

// Who has a mark in this cell? null if the cell is empty (or the index is off the board).
fun cellOwner(board: String, index: Int): Player? =
    board.getOrNull(index)?.let { playerOf(it) }

// Looks for a line with three equal marks (win), then for a full board (draw).
fun gameResult(board: String): GameResult {
    for (line in winningLines) {
        val mark = board[line[0]]
        val owner = playerOf(mark)
        if (owner != null && mark == board[line[1]] && mark == board[line[2]]) {
            return GameResult.Win(owner)
        }
    }
    return if (board.contains(EMPTY_CELL)) GameResult.InProgress else GameResult.Draw
}

// Puts the current player's mark in the cell. If the cell is taken, or the game
// already ended, the board comes back unchanged.
fun playMove(board: String, index: Int): String {
    if (index !in board.indices) return board
    if (board[index] != EMPTY_CELL) return board
    if (gameResult(board) != GameResult.InProgress) return board
    return board.substring(0, index) + markOf(currentPlayer(board)) + board.substring(index + 1)
}
