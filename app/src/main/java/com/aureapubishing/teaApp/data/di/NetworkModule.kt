package com.aureapubishing.teaApp.data.di

import com.aureapubishing.teaApp.data.remote.api.CatalogApiService
import com.aureapubishing.teaApp.data.remote.network.RetrofitClient
import com.aureapubishing.teaApp.data.remote.api.InfusionApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideCatalogApiService(): CatalogApiService {
        return RetrofitClient.catalogApi
    }

    @Provides
    @Singleton
    fun provideInfusionApiService(): InfusionApiService {
        return RetrofitClient.infusionApi
    }
}
