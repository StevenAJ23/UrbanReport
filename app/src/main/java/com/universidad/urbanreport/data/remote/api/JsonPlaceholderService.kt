package com.universidad.urbanreport.data.remote.api

import com.universidad.urbanreport.data.remote.dto.PostDto
import retrofit2.http.GET
import retrofit2.http.Path

interface JsonPlaceholderService {

    @GET("posts")
    suspend fun getPosts(): List<PostDto>

    @GET("posts/{id}")
    suspend fun getPostById(@Path("id") id: Int): PostDto
}
