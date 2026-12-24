package com.cst3115.enterprise.week6demotest

import retrofit2.http.GET

interface ApiService {
    @GET ("comments")
    suspend fun getPosts(): List<Post>
}