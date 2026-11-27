package dmak.boggle.game.data

import dmak.boggle.game.data.local.GameResultsDao
import dmak.boggle.game.domain.model.GameResult
import dmak.boggle.game.domain.repository.GameResultsRepository
import dmak.boggle.game.toDomain
import dmak.boggle.game.toEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton


@Singleton
class GameResultsRepositoryImpl @Inject constructor(
    private val dao: GameResultsDao
) : GameResultsRepository {
    override fun getTopResults(limit: Int): Flow<List<GameResult>> =
        dao.getTopResults(limit).map { entities ->
            entities.map { it.toDomain() }
        }


    override suspend fun saveResults(result: GameResult) {
       dao.insert(result.toEntity())
    }

    override suspend fun clearResults() {
        dao.clearAll()
    }

}