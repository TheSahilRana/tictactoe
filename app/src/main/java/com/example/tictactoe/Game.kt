package com.example.tictactoe

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TicTacToeGame() {
    var board by remember { mutableStateOf(List(9) { "" }) }
    var currentPlayer by remember { mutableStateOf("X") }
    var winner by remember { mutableStateOf("") }

    fun checkWinner(board: List<String>): String {
        val winningPositions = listOf(
            listOf(0, 1, 2),
            listOf(3, 4, 5),
            listOf(6, 7, 8),
            listOf(0, 3, 6),
            listOf(1, 4, 7),
            listOf(2, 5, 8),
            listOf(0, 4, 8),
            listOf(2, 4, 6)
        )

        for (position in winningPositions) {
            val (a, b, c) = position
            if (board[a].isNotEmpty() && board[a] == board[b] && board[b] == board[c]) {
                return board[a]
            }
        }
        return ""
    }

    fun updateCell(index: Int) {
        if (board[index] != "" || winner != "") return

        board = board.toMutableList().also {
            it[index] = currentPlayer
        }

        val result = checkWinner(board)

        if (result != "") {
            winner = result
        } else if (!board.contains("")) {
            winner = "Draw"
        } else {
            currentPlayer = if (currentPlayer == "X") "O" else "X"
        }
    }


    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxSize().padding(16.dp)
    ) {
        Text(
            text = if (winner == "") "Turn: $currentPlayer" else "Winner: $winner",
            fontSize = 24.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        for (row in 0..2) {
            Row {
                for (col in 0..2) {
                    val index = row * 3 + col

                    Box(
                        modifier = Modifier
                            .size(100.dp)
                            .padding(4.dp)
                            .background(Color(0xFF48756F))
                            .clickable { updateCell(index) },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = board[index], fontSize = 32.sp)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            board = List(9) { "" }
            currentPlayer = "X"
            winner = ""
        }, colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFF2E1125), // Background color
            contentColor = Color.White    // Text/Icon color
        )) {
            Text("Restart")
        }
    }
}