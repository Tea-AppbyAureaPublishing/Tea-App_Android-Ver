package com.aureapubishing.teaApp.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class TeaStoreDto(
    val id: Int,
    val name: String,
    val websiteUrl: String,
    val productUrl: String,
    val price: String? = null,
    val currency: String? = null,
    val checkedAt: String? = null
)