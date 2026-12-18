package com.aureapubishing.teaApp.data.remote.api

// Una interfaz puede hereder de otras interfaces
interface TeaAppApi: AuthApiService, InfusionApiService, PersonalTeaApiService, CatalogApiService