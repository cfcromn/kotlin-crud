package com.example.kotlin_crud.service

import com.example.kotlin_crud.dto.request.CreateBoardRequest

interface CreateBoardService {
    fun execute(request: CreateBoardRequest)
}