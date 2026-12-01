package com.aureapubishing.teaApp.data.remote

import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import retrofit2.Retrofit
import okhttp3.MediaType.Companion.toMediaType

object ApiClient {

    //Ahora mismo solo funciona en Local de cada persona y cambiar la ip aquí |
    private const val BASE_URL = "http://172.31.22.130:3000/"

    private val json = Json {
        ignoreUnknownKeys = true
        isLenient = true
    }

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(
            json.asConverterFactory(
                "application/json".toMediaType()
            )
        )
        .build()

    val apiService: ApiService = retrofit.create(ApiService::class.java)
}