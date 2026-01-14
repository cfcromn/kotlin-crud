package com.example.kotlin_crud.service.impl

import com.example.kotlin_crud.dto.request.CreateBoardRequest
import com.example.kotlin_crud.entity.BoardEntity
import com.example.kotlin_crud.repostiroy.BoardRepository
import com.example.kotlin_crud.service.CreateBoardService
import org.springframework.stereotype.Service

@Service
class CreateBoardServiceImpl(

    private val boardRepository: BoardRepository,

    ) : CreateBoardService {

    override fun execute(request: CreateBoardRequest) {
        val boardEntity = BoardEntity(
            title = request.title,
            content = request.content
        )

        boardRepository.save(boardEntity)
    }
}