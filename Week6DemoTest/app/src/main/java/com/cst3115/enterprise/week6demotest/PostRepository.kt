package com.cst3115.enterprise.week6demotest

class PostRepository {
    private  val apiService = RetrofitClient.apiService
    suspend fun getPosts(): List<Post> = apiService.getPosts()
}