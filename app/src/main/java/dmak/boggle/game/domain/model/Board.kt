package dmak.boggle.game.domain.model

data class Board(val letters: List<List<Char>>) {
    fun flatLetters(): List<Char> = letters.flatten()
}
