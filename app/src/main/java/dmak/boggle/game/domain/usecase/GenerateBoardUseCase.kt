package dmak.boggle.game.domain.usecase

import dmak.boggle.game.domain.model.Board
import javax.inject.Inject

class GenerateBoardUseCase @Inject constructor() {
    private val cubeSet = listOf(
        "АВЕИРС",
        "АКЛНОТ",
        "БЕКМОР",
        "ГЕИНСТ",
        "РУДЕЛО",
        "ЖИНПСТ",
        "ЗАЕКНУ",
        "ЙВЕОРС",
        "ЛМОПТУ",
        "НСТУХЯ",
        "ЫДЕКРЯ",
        "БЕЛНОЦ",
        "ГЕМПУФ",
        "ДИКОСЩ",
        "ЖЗЛНТЮ",
        "ВЕМОРЧ"
    )

    operator fun invoke(): Board {
        val cubes = cubeSet.shuffled()
        val grid = List(4) { row ->
            List(4) { col ->
                cubes[row * 4 + col].random()

            }
        }
        return Board(grid)
    }
}