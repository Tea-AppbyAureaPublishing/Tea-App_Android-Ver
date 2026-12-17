package com.aureapubishing.teaApp.data.di

import com.aureapubishing.teaApp.data.repository.FavoritesRepositoryImpl
import com.aureapubishing.teaApp.domain.repository.FavoritesRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object FavoritesModule {

    @Provides
    @Singleton
    fun provideFavoritesRepository(
        implementation: FavoritesRepositoryImpl
    ): FavoritesRepository = implementation
}