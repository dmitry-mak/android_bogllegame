package dmak.boggle.game.presentation

import dmak.boggle.game.domain.model.Board

data class GameUiState(
    val board: Board = Board(emptyList()),
    val currentWord: String = "",
    val usedCellIndices: List<Int> = emptyList(),
    val timeLeft: Int = 120,
    val totalScore: Int = 0,
    val lastWordScore: Int = 0,
    val message: String = "Думай, составляй, продолжай",
    val usedWords: Set<String> = emptySet(),
    val isGameOver: Boolean = false,
)
