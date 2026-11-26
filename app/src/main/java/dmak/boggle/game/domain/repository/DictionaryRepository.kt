package dmak.boggle.game.domain.repository


interface DictionaryRepository {
    suspend fun getDictionary(): Set<String>
}