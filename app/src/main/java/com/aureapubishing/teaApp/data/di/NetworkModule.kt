package com.aureapubishing.teaApp.data.di

import com.aureapubishing.teaApp.data.remote.api.AuthApiService
import com.aureapubishing.teaApp.data.remote.api.CatalogApiService
import com.aureapubishing.teaApp.data.remote.api.InfusionApiService
import com.aureapubishing.teaApp.data.remote.api.PersonalTeaApiService
import com.aureapubishing.teaApp.data.remote.network.AuthInterceptor
import com.aureapubishing.teaApp.data.remote.network.RetrofitClient
import com.aureapubishing.teaApp.data.remote.api.FavoritesApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideOkHttpClient(
        authInterceptor: AuthInterceptor
    ): OkHttpClient {
        return RetrofitClient.createOkHttpClient(
            authInterceptor
        )
    }

    @Provides
    @Singleton
    fun provideRetrofit(
        client: OkHttpClient
    ): Retrofit {
        return RetrofitClient.createRetrofit(client)
    }

    @Provides
    @Singleton
    fun provideCatalogApiService(
        retrofit: Retrofit
    ): CatalogApiService {
        return retrofit.create(CatalogApiService::class.java)
    }

    @Provides
    @Singleton
    fun providePersonalTeaApiService(
        retrofit: Retrofit
    ): PersonalTeaApiService {
        return retrofit.create(PersonalTeaApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideAuthApiService(
        retrofit: Retrofit
    ): AuthApiService {
        return retrofit.create(AuthApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideInfusionApiService(
        retrofit: Retrofit
    ): InfusionApiService {
        return retrofit.create(InfusionApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideFavoritesApiService(
        retrofit: Retrofit
    ): FavoritesApiService {
        return retrofit.create(FavoritesApiService::class.java)
    }
}
