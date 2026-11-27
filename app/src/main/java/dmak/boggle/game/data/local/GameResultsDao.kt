package dmak.boggle.game.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow


@Dao
interface GameResultsDao {

    @Query("SELECT * FROM game_results ORDER BY score DESC LIMIT :limit")
    fun getTopResults(limit: Int): Flow<List<GameResultEntity>>

    @Insert
    suspend fun insert(entity: GameResultEntity)

    @Query("DELETE FROM game_results")
    suspend fun clearAll()
}