package dmak.boggle.game.domain.usecase

import javax.inject.Inject

class CalculateScoreUseCase @Inject constructor() {

    private val lettersScore = mapOf(
        'А' to 1,
        'Б' to 3,
        'В' to 1,
        'Г' to 3,
        'Д' to 2,
        'Е' to 1,
        'Ё' to 3,
        'Ж' to 5,
        'З' to 5,
        'И' to 1,
        'Й' to 4,
        'К' to 2,
        'Л' to 2,
        'М' to 2,
        'Н' to 1,
        'О' to 1,
        'П' to 2,
        'Р' to 1,
        'С' to 1,
        'Т' to 2,
        'У' to 1,
        'Ф' to 10,
        'Х' to 5,
        'Ц' to 5,
        'Ч' to 5,
        'Ш' to 8,
        'Щ' to 10,
        'Ы' to 4,
        'Э' to 8,
        'Ю' to 8,
        'Я' to 3,
        'Ъ' to 10,
        'Ь' to 3
    )

    operator fun invoke(word: String): Int {
        val base = word.sumOf { lettersScore[it] ?: 0 }

        return when (word.length) {
            3, 4 -> base
            5 -> base * 2
            6 -> base * 3
            7, 8 -> base * 5
            else -> base * 10
        }
    }
}