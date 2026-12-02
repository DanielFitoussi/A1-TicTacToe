package com.danielfitoussi.tictactoe.ui.game

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.danielfitoussi.tictactoe.R
import com.danielfitoussi.tictactoe.game.GameResult
import com.danielfitoussi.tictactoe.game.Player
import com.danielfitoussi.tictactoe.game.cellOwner
import com.danielfitoussi.tictactoe.game.currentPlayer
import com.danielfitoussi.tictactoe.game.gameResult
import com.danielfitoussi.tictactoe.ui.theme.ThemePreviews
import com.danielfitoussi.tictactoe.ui.theme.TicTacToeTheme
import com.danielfitoussi.tictactoe.ui.theme.spacing

// Stateless: it only draws the board it is given and reports taps upward.
@Composable
fun GameScreen(
    board: String,
    onCellClick: (Int) -> Unit,
    onPlayAgain: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val result = gameResult(board)
    val gameOver = result != GameResult.InProgress

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(MaterialTheme.spacing.l),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.xl),
    ) {
        Text(
            text = when (result) {
                GameResult.InProgress ->
                    stringResource(R.string.turn_status, playerText(currentPlayer(board)))
                is GameResult.Win ->
                    stringResource(R.string.win_status, playerText(result.player))
                GameResult.Draw -> stringResource(R.string.draw_status)
            },
            style = MaterialTheme.typography.headlineMedium,
        )

        // The board stands for a physical board, so it is left to right in every language.
        // It takes the space left after the status and the button (weight), so it always fits.
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Board(
                board = board,
                gameOver = gameOver,
                onCellClick = onCellClick,
                modifier = Modifier.weight(1f, fill = false),
            )
        }

        // Always in the layout, so the board keeps the same size. While the game is going it is
        // invisible, disabled and removed from the accessibility tree (screen readers skip it).
        Button(
            onClick = onPlayAgain,
            enabled = gameOver,
            modifier = if (gameOver) {
                Modifier
            } else {
                Modifier
                    .alpha(0f)
                    .clearAndSetSemantics {}
            },
        ) {
            Text(text = stringResource(R.string.play_again))
        }
    }
}

// 3 rows of 3 cells. The cell at row r, column c has index r * 3 + c.
@Composable
private fun Board(
    board: String,
    gameOver: Boolean,
    onCellClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    // Square: the side is the smallest of the width, 400dp and the height it is given.
    Column(
        modifier = modifier
            .widthIn(max = 400.dp)
            .aspectRatio(1f, matchHeightConstraintsFirst = true),
        verticalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.s),
    ) {
        for (row in 0..2) {
            Row(horizontalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.s)) {
                for (column in 0..2) {
                    val index = row * 3 + column
                    Cell(
                        board = board,
                        index = index,
                        gameOver = gameOver,
                        onClick = { onCellClick(index) },
                        modifier = Modifier
                            .weight(1f)
                            .aspectRatio(1f),
                    )
                }
            }
        }
    }
}

// One square. It can be tapped only while it is empty and the game is still going.
@Composable
private fun Cell(
    board: String,
    index: Int,
    gameOver: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val owner = cellOwner(board, index)

    Surface(
        onClick = onClick,
        enabled = owner == null && !gameOver,
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surfaceVariant,
        contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center,
        ) {
            if (owner != null) {
                Text(
                    text = playerText(owner),
                    style = MaterialTheme.typography.displayMedium,
                    color = when (owner) {
                        Player.X -> MaterialTheme.colorScheme.primary
                        Player.O -> MaterialTheme.colorScheme.tertiary
                    },
                )
            }
        }
    }
}

@Composable
private fun playerText(player: Player): String = when (player) {
    Player.X -> stringResource(R.string.player_x)
    Player.O -> stringResource(R.string.player_o)
}

// X has 2 marks and O has 1, so it is O's turn and there is no Play again button.
@ThemePreviews
@Composable
private fun GameScreenInProgressPreview() {
    TicTacToeTheme {
        Surface {
            GameScreen(board = "XO--X----", onCellClick = {}, onPlayAgain = {})
        }
    }
}

// X has the top row: the result shows and Play again appears.
@ThemePreviews
@Composable
private fun GameScreenFinishedPreview() {
    TicTacToeTheme {
        Surface {
            GameScreen(board = "XXXOO----", onCellClick = {}, onPlayAgain = {})
        }
    }
}
