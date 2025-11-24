package com.example.myapplication.repository
import com.example.myapplication.data.model.Post
import com.example.myapplication.data.remote.RetrofitInstance
import com.example.myapplication.data.remote.ApiService

class PostRepository {

    //funcion que obtiene los post desde la API

    suspend fun getPosts(): List<Post> {
        return RetrofitInstance.api.getPosts()
    }
}