package com.aureapubishing.teaApp.data.di

import com.aureapubishing.teaApp.data.repository.CatalogRepositoryImpl
import com.aureapubishing.teaApp.data.repository.TeaRepositoryImpl
import com.aureapubishing.teaApp.domain.repository.CatalogRepository
import com.aureapubishing.teaApp.domain.repository.TeaRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindCatalogRepository(
        implementation: CatalogRepositoryImpl
    ): CatalogRepository

    @Binds
    @Singleton
    abstract fun bindTeaRepository(
        implementation: TeaRepositoryImpl
    ): TeaRepository
}
