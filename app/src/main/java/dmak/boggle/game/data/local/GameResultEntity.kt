package dmak.boggle.game.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "game_results")
data class GameResultEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val score: Int,
    val wordsCount: Int,
    val timeStamp: Long,
    val rules: String
)