package com.example.kotlin_crud.service

import com.example.kotlin_crud.dto.response.FindBoardResponse

interface FindAllBoardService {
    fun execute(): List<FindBoardResponse>
}