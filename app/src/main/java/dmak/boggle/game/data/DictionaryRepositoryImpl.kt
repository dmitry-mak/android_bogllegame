package dmak.boggle.game.data

import android.content.Context
import androidx.compose.ui.text.toLowerCase
import dagger.hilt.android.qualifiers.ApplicationContext
import dmak.boggle.game.domain.repository.DictionaryRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton


@Singleton
class DictionaryRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context
) : DictionaryRepository {

    private var cache: Set<String>? = null

    override suspend fun getDictionary(): Set<String> =
        cache ?: load().also { cache = it }

    private suspend fun load(): Set<String> = withContext(Dispatchers.IO) {
        context.assets.open("russianNounsDictionary.txt")
            .bufferedReader()
            .useLines { lines ->
                lines.map { it.trim().lowercase() }
                    .filter { it.isNotEmpty() }
                    .toSet()
            }
    }
}