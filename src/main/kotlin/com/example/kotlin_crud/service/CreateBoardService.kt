package com.example.kotlin_crud.service

import com.example.kotlin_crud.dto.request.BoardRequest

interface CreateBoardService {
    fun execute(request: BoardRequest)
}