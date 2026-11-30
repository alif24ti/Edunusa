package com.example.edunusa.data.model

import com.google.gson.annotations.SerializedName

data class Materi(
    val id: Long,
    val judul: String,
    val pemateri: String,
    @SerializedName("created_at")
    val createdAt: String? = null
)
