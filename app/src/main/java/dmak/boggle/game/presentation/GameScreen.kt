package dmak.boggle.game.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle


@Composable
fun GameScreen(
    onBack: () -> Unit,
    viewModel: GameViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Start
        ) {
            TextButton(
                onClick = onBack
            ) {
                Text(
                    text = "← Назад",
                    fontSize = 20.sp
                )
            }
        }

        TimerView(state.timeLeft)

        WordInputField(
            word = state.currentWord,
            onDeleteLetter = viewModel::onDeleteLetter,
            enabled = !state.isGameOver
        )

        Spacer(Modifier.height(16.dp))

        BoardGrid(
            board = state.board.letters,
            usedIndices = state.usedCellIndices,
            onLetterClick = viewModel::onLetterClick,
            enabled = !state.isGameOver
        )

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = viewModel::onSubmit,
            enabled = !state.isGameOver && state.currentWord.isNotEmpty(),
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) { Text("Отправить", fontSize = 18.sp) }

        Spacer(Modifier.height(12.dp))

        MessageView(state.message)

        ScoreView(
            total = state.totalScore,
            last = state.lastWordScore,
            count = state.usedWords.size
        )

        if (state.isGameOver) {
            Spacer(Modifier.height(12.dp))
            Button(onClick = viewModel::onRestart) {
                Text("Начать заново")
            }
        }
    }
}

@Composable
private fun TimerView(timeLeft: Int) {
    Text(
        text = "Осталось: $timeLeft сек.",
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold,
        color = if (timeLeft <= 15) Color.Red else Color.DarkGray
    )
}

@Composable
private fun WordInputField(word: String, onDeleteLetter: () -> Unit, enabled: Boolean) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .height(56.dp)
                .background(Color(0xFFF4F6F9), RoundedCornerShape(8.dp))
                .border(1.dp, Color.LightGray, RoundedCornerShape(8.dp))
                .padding(horizontal = 12.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Text(
                text = if (word.isEmpty()) "Нажми на букву" else word,
                color = if (word.isEmpty()) Color.Gray else Color.Black,
                fontSize = 22.sp,
                maxLines = 1
            )
        }
        FilledTonalIconButton(onClick = onDeleteLetter, enabled = enabled) {
            Text("⌫", fontSize = 20.sp)
        }
    }
}

@Composable
private fun BoardGrid(
    board: List<List<Char>>,
    usedIndices: List<Int>,
    onLetterClick: (Int, Char) -> Unit,
    enabled: Boolean
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        board.forEachIndexed { rowIndex, row ->
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                row.forEachIndexed { colIndex, letter ->
                    val flatIndex = rowIndex * 4 + colIndex
                    val isUsed = usedIndices.contains(flatIndex)

                    Button(
                        onClick = { onLetterClick(flatIndex, letter) },
                        enabled = enabled && !isUsed,
                        modifier = Modifier.size(72.dp),
                        shape = RoundedCornerShape(12.dp),
                        contentPadding = PaddingValues(0.dp)
                    ) {
                        Text(
                            letter.toString(),
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun MessageView(message: String) {
    Text(
        text = message,
        modifier = Modifier.fillMaxWidth(),
        textAlign = TextAlign.Center,
        fontSize = 16.sp,
        color = Color(0xFF2C3E50)
    )
}

@Composable
private fun ScoreView(total: Int, last: Int, count: Int) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text("Слов: $count", fontWeight = FontWeight.Bold)
        if (last > 0) Text("Последнее: +$last", color = Color.Gray)
        Text("Всего: $total", fontWeight = FontWeight.Bold, color = Color(0xFF27AE60))
    }
}