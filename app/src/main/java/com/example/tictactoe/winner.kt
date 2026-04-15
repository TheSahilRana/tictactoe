package com.example.tictactoe

//fun checkWinner(board: List<String>): String {
//    val winningPositions = listOf(
//        listOf(0, 1, 2),
//        listOf(3, 4, 5),
//        listOf(6, 7, 8),
//        listOf(0, 3, 6),
//        listOf(1, 4, 7),
//        listOf(2, 5, 8),
//        listOf(0, 4, 8),
//        listOf(2, 4, 6)
//    )
//
//    for (position in winningPositions) {
//        val (a, b, c) = position
//        if (board[a].isNotEmpty() && board[a] == board[b] && board[b] == board[c]) {
//            return board[a]
//        }
//    }
//    return ""
//}