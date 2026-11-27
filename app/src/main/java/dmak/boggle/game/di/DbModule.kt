package dmak.boggle.game.di

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import dmak.boggle.game.data.local.GameDb
import dmak.boggle.game.data.local.GameResultsDao
import javax.inject.Singleton


@Module
//@Singleton
@InstallIn(SingletonComponent::class)
object DbModule {

    @Provides
    @Singleton
    fun provideDb(@ApplicationContext context: Context): GameDb =
        Room.databaseBuilder(
            context,
            GameDb::class.java,
            "boggle_game_db"
        ).build()

    @Provides
    fun provideGameResultsDao(db: GameDb): GameResultsDao = db.gameResultsDao()
}