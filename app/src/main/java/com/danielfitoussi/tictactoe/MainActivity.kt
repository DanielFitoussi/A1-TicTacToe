package com.danielfitoussi.tictactoe

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.danielfitoussi.tictactoe.game.EMPTY_BOARD
import com.danielfitoussi.tictactoe.game.playMove
import com.danielfitoussi.tictactoe.ui.game.GameScreen
import com.danielfitoussi.tictactoe.ui.theme.TicTacToeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TicTacToeTheme {
                // The only state in the app: a String, so rememberSaveable keeps it on rotation.
                var board by rememberSaveable { mutableStateOf(EMPTY_BOARD) }

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    GameScreen(
                        board = board,
                        onCellClick = { index -> board = playMove(board, index) },
                        onPlayAgain = { board = EMPTY_BOARD },
                        modifier = Modifier.padding(innerPadding),
                    )
                }
            }
        }
    }
}
