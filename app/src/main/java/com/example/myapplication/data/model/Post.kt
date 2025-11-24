package com.example.myapplication.data.model

data class Post (
    val userId: Int, //id del usuario que croe el post
    val id: Int, // ID del post
    val title: String, // titulo del post
    val body: String //Cuerpo o contenido del post
    )