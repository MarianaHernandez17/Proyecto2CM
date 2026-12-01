package com.example.appzelda.data

import java.util.concurrent.TimeUnit
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path

interface HyruleApi {
    @GET("category/{category}")
    suspend fun getCategory(@Path("category") category: String): CategoryResponse
}

object ApiClient {
    private const val BASE_URL = "https://api.hyrule-compendium.com/v3/compendium/"

    private val okHttp = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(15, TimeUnit.SECONDS)
        .build()

    val service: HyruleApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttp)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(HyruleApi::class.java)
    }
}