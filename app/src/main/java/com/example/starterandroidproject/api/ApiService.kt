package com.example.starterandroidproject.api

import com.example.starterandroidproject.data.User
import retrofit2.http.GET

interface ApiService {
    @GET("users")
    suspend fun getUsers(): List<User>

    companion object {
        const val BASE_URL = "https://jsonplaceholder.typicode.com/"
    }
}
