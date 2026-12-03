package com.danielfitoussi.tictactoe.game

import org.junit.Assert.assertEquals
import org.junit.Test

class GameTest {

    // Plays the given cells one after the other, starting from an empty board.
    private fun play(vararg cells: Int): String =
        cells.fold(EMPTY_BOARD) { board, cell -> playMove(board, cell) }

    @Test
    fun xStarts() {
        assertEquals(Player.X, currentPlayer(EMPTY_BOARD))
    }

    @Test
    fun turnsAlternate() {
        assertEquals(Player.O, currentPlayer(play(0)))
        assertEquals(Player.X, currentPlayer(play(0, 1)))
    }

    @Test
    fun takenCellCannotBePlayed() {
        val board = play(0)
        assertEquals(board, playMove(board, 0))
    }

    @Test
    fun rowWin() {
        // X takes 0, 1, 2
        assertEquals(GameResult.Win(Player.X), gameResult(play(0, 3, 1, 4, 2)))
    }

    @Test
    fun oWins() {
        // O takes 3, 4, 5 (X has 0, 1, 8 and no line)
        assertEquals(GameResult.Win(Player.O), gameResult(play(0, 3, 1, 4, 8, 5)))
    }

    @Test
    fun columnWin() {
        // X takes 0, 3, 6
        assertEquals(GameResult.Win(Player.X), gameResult(play(0, 1, 3, 2, 6)))
    }

    @Test
    fun diagonalWin() {
        // X takes 0, 4, 8
        assertEquals(GameResult.Win(Player.X), gameResult(play(0, 1, 4, 2, 8)))
    }

    @Test
    fun draw() {
        // XOX / XOO / OXX, no line
        assertEquals(GameResult.Draw, gameResult(play(0, 1, 2, 4, 3, 5, 7, 6, 8)))
    }

    @Test
    fun winOnLastMoveIsAWinNotADraw() {
        // XOX / OXO / OXX: the 9th move fills the board and completes X's diagonal
        assertEquals(GameResult.Win(Player.X), gameResult(play(0, 1, 2, 3, 4, 5, 7, 6, 8)))
    }

    @Test
    fun cellOwnerOfEmptyCellIsNull() {
        assertEquals(null, cellOwner(EMPTY_BOARD, 4))
    }

    @Test
    fun cellOwnerReturnsWhoPlayed() {
        val board = play(0, 1)
        assertEquals(Player.X, cellOwner(board, 0))
        assertEquals(Player.O, cellOwner(board, 1))
        assertEquals(null, cellOwner(board, 2))
    }

    @Test
    fun cellOwnerOutsideBoardIsNull() {
        assertEquals(null, cellOwner(EMPTY_BOARD, -1))
        assertEquals(null, cellOwner(EMPTY_BOARD, 9))
    }

    @Test
    fun noMovesAfterGameEnded() {
        val board = play(0, 3, 1, 4, 2) // X already won
        assertEquals(board, playMove(board, 8))
    }
}
