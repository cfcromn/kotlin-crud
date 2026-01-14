package com.example.kotlin_crud.dto.response

import java.time.LocalDateTime

data class FindBoardResponse(
    val id: Long,
    val title: String,
    val content: String,
    val createdAt: LocalDateTime?,
    val updatedAt: LocalDateTime?,
)