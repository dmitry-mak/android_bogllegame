package dmak.boggle.game.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dmak.boggle.game.domain.usecase.CalculateScoreUseCase
import dmak.boggle.game.domain.usecase.GenerateBoardUseCase
import dmak.boggle.game.domain.usecase.ValidateWordUseCase
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class GameViewModel @Inject constructor(
    private val generateBoard: GenerateBoardUseCase,
    private val validateWord: ValidateWordUseCase,
    private val calculateScore: CalculateScoreUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(GameUiState())
    val state: StateFlow<GameUiState> = _state.asStateFlow()

    init {
        startNewGame()
    }

    private var timerJob: Job? = null

    fun onLetterClick(flatIndex: Int, letter: Char) {
        if (_state.value.isGameOver) return
        _state.update {
            it.copy(
                currentWord = it.currentWord + letter,
                usedCellIndices = it.usedCellIndices + flatIndex
            )
        }
    }

    fun onDeleteLetter() {
        _state.update {
            it.copy(
                currentWord = it.currentWord.dropLast(1),
                usedCellIndices = it.usedCellIndices.dropLast(1)

            )
        }
    }

    fun onSubmit() {
        val s = _state.value
        if (s.isGameOver || s.currentWord.isEmpty()) return

        viewModelScope.launch {
            when (val result = validateWord(s.currentWord, s.usedWords)) {
                is ValidateWordUseCase.Result.Valid -> {
                    val score = calculateScore(result.word)
                    _state.update {
                        it.copy(
                            currentWord = "",
                            usedCellIndices = emptyList(),
                            totalScore = it.totalScore + score,
                            lastWordScore = score,
                            usedWords = it.usedWords + result.word,
                            message = "Слово ${result.word} засчитано! $score очков"
                        )
                    }
                }

                is ValidateWordUseCase.Result.Error -> {
                    _state.update {
                        it.copy(message = result.message)
                    }
                }
            }
        }
    }

    fun onRestart() = startNewGame()


    private fun startNewGame() {
        timerJob?.cancel()
        _state.value = GameUiState(board = generateBoard())
        timerJob = viewModelScope.launch {
            while (_state.value.timeLeft > 0) {
                delay(1000)
                _state.update { it.copy(timeLeft = it.timeLeft - 1) }
            }
            _state.update {
                it.copy(
                    isGameOver = true,
                    message = "Время вышло. Ваш результат: $(it.totalScore) очков"
                )
            }
        }
    }
}

