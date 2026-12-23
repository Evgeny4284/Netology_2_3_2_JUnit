package ru.netology

data class Likes(
    val count: Int = 0
)

data class Comments(
    val count: Int = 0
)

data class Post(
    val id: Int = 0,
    val ownerId: Int = 0,
    val fromId: Int = 0,
    val date: Int = 0,
    val text: String = "",
    val likes: Likes = Likes(),
    val comments: Comments = Comments()
)