package com.aureapubishing.teaApp.data.di

import com.aureapubishing.teaApp.data.repository.AuthRepositoryImpl
import com.aureapubishing.teaApp.data.repository.CatalogRepositoryImpl
import com.aureapubishing.teaApp.data.repository.InfusionRepositoryImpl
import com.aureapubishing.teaApp.data.repository.TeaRepositoryImpl
import com.aureapubishing.teaApp.data.repository.PersonalTeaRepositoryImpl
import com.aureapubishing.teaApp.domain.repository.PersonalTeaRepository
import com.aureapubishing.teaApp.domain.repository.AuthRepository
import com.aureapubishing.teaApp.domain.repository.CatalogRepository
import com.aureapubishing.teaApp.domain.repository.InfusionRepository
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
    abstract fun bindAuthRepository(
        implementation: AuthRepositoryImpl
    ): AuthRepository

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

    @Binds
    @Singleton
    abstract fun bindInfusionRepository(
        implementation: InfusionRepositoryImpl
    ): InfusionRepository

    @Binds
    @Singleton
    abstract fun bindPersonalTeaRepository(
        implementation: PersonalTeaRepositoryImpl
    ): PersonalTeaRepository
}
