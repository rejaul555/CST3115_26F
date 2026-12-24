package com.example.techfix.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

// Demo endpoint shape. The app deliberately falls back to local seed data when offline/unavailable.
data class RemoteTask(
    val id: Int,
    val clientName: String,
    val address: String,
    val description: String,
    val latitude: Double,
    val longitude: Double
)

interface TaskApi {
    @GET("tasks") suspend fun getTasks(): List<RemoteTask>

    companion object {
        fun create(): TaskApi = Retrofit.Builder()
            .baseUrl("https://example.com/api/") // Replace with your service URL.
            .addConverterFactory(GsonConverterFactory.create())
            .build().create(TaskApi::class.java)
    }
}
