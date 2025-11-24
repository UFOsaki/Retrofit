package com.example.myapplication.data.remote
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

//singleton que contiene la configuracion de Retrofit

object RetrofitInstance {
    val api: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl("https://jsonplaceholder.typicode.com") //base url de la api
            .addConverterFactory(GsonConverterFactory.create())//conversor json
            .build()
            .create(ApiService::class.java) //implementa la interfaz api service

    }

}