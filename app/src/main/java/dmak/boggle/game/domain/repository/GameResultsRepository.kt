package dmak.boggle.game.domain.repository

import dmak.boggle.game.domain.model.GameResult
import kotlinx.coroutines.flow.Flow


interface GameResultsRepository {
    fun getTopResults(limit: Int = 10): Flow<List<GameResult>>
    suspend fun saveResults(result: GameResult)
    suspend fun clearResults()
}