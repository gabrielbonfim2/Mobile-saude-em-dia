package com.example.aulamobile.network

import com.google.gson.annotations.SerializedName

// Cada item do JSON: {"id": "...", "img_src": "..."}
data class MarsPhoto(
    val id: String,
    @SerializedName("img_src") val imgSrc: String
)
