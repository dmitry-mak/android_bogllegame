package dmak.boggle.game.domain.usecase

import dmak.boggle.game.domain.model.Board
import dmak.boggle.game.domain.repository.DictionaryRepository
import javax.inject.Inject

class ValidateWordUseCase @Inject constructor(
    private val dictionaryRepository: DictionaryRepository
) {
    sealed interface Result {
        data class Valid(val word: String) : Result
        data class Error(val message: String) : Result
    }

    suspend operator fun invoke(
        word: String,
//        board: Board,
        usedWords: Set<String>
    ): Result {

        if (word.isEmpty()) return Result.Error("Необходимо ввести слово")
        if (word.length < 3) return Result.Error("Слово не может быть короче 3 букв")
        if (usedWords.contains(word)) return Result.Error("Слово $word уже было")

        val dict = dictionaryRepository.getDictionary()
        if (!dict.contains(word.lowercase())) {
            return Result.Error("Слова $word нет в словаре")
        }
        return Result.Valid(word)
    }
}