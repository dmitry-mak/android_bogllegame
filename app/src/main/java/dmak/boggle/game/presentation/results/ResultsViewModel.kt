package dmak.boggle.game.presentation.results

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import dmak.boggle.game.domain.model.GameResult
import dmak.boggle.game.domain.repository.GameResultsRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject


@HiltViewModel
class ResultsViewModel @Inject constructor(
    gameResultsRepository: GameResultsRepository
) : ViewModel() {

    val topResults: StateFlow<List<GameResult>> =
        gameResultsRepository.getTopResults(10)
            .stateIn(
                scope = CoroutineScope(Dispatchers.Main + SupervisorJob()),
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = emptyList()
            )
}