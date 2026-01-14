package com.example.kotlin_crud.service

import com.example.kotlin_crud.dto.response.FindBoardResponse

interface FindBoardService {
    fun execute(boardId: Long): FindBoardResponse
}