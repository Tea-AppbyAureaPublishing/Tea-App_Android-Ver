package com.aureapubishing.teaApp.domain.model

data class TeaStore(
    val id: Int,
    val name: String,
    val websiteUrl: String,
    val productUrl: String,
    val price: String?,
    val currency: String?,
    val checkedAt: String?
)
