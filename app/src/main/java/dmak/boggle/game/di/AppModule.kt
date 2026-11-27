package dmak.boggle.game.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dmak.boggle.game.data.DictionaryRepositoryImpl
import dmak.boggle.game.data.GameResultsRepositoryImpl
import dmak.boggle.game.domain.repository.DictionaryRepository
import dmak.boggle.game.domain.repository.GameResultsRepository
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    @Binds
    @Singleton
    abstract fun bindDictionaryRepository(
        impl: DictionaryRepositoryImpl
    ): DictionaryRepository

    @Binds
    @Singleton
    abstract fun bindGameResultRepository(
        impl: GameResultsRepositoryImpl
    ): GameResultsRepository
}