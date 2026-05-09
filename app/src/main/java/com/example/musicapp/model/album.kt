package com.example.musicapp.model

data class Album(
    val id: String? = null,
    val title: String,
    val artist: String,
    val image: String,
    val description: String? = null
)