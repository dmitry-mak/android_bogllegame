package dmak.boggle.game

import dmak.boggle.game.data.local.GameResultEntity
import dmak.boggle.game.domain.model.GameResult


fun GameResultEntity.toDomain(): GameResult = GameResult(
    id = id,
    score = score,
    wordsCount = wordsCount,
    timeStamp = timeStamp,
    rules = rules
)

fun GameResult.toEntity(): GameResultEntity = GameResultEntity(
    id = id,
    score = score,
    wordsCount = wordsCount,
    timeStamp = timeStamp,
    rules = rules
)