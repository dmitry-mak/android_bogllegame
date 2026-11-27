package dmak.boggle.game.domain.model

data class GameResult(
    val id: Long = 0,
    val score: Int,
    val wordsCount: Int,
    val timeStamp: Long = System.currentTimeMillis(),
    val rules: String = "SIMPLE"
)
