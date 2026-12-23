package ru.netology

data class Comment(
    val id: Int = 0,
    val fromId: Int = 0,
    val date: Int = 0,
    val text: String = "",
    val replyToUser: Int? = null,
    val replyToComment: Int? = null
)