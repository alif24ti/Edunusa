package com.example.edunusa.data.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    const val BASE_URL = "https://ijbfaszygukzifraliux.supabase.co/rest/v1/"
    const val API_KEY = "sb_publishable_-ZczjwbMTepYJTwIf3Ax2g_H46zwssJ"

    val service: MateriApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(MateriApiService::class.java)
    }
}
