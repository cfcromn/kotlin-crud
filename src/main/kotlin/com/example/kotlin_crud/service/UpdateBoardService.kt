package com.example.kotlin_crud.service

import com.example.kotlin_crud.dto.request.BoardRequest

interface UpdateBoardService {
    fun execute(boardId: Long, request: BoardRequest)
}