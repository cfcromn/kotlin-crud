package com.example.kotlin_crud.service.impl

import com.example.kotlin_crud.dto.request.BoardRequest
import com.example.kotlin_crud.entity.BoardEntity
import com.example.kotlin_crud.repostiroy.BoardRepository
import com.example.kotlin_crud.service.CreateBoardService
import jakarta.transaction.Transactional
import org.springframework.stereotype.Service

@Service
class CreateBoardServiceImpl(

    private val boardRepository: BoardRepository,

    ) : CreateBoardService {

    @Transactional
    override fun execute(request: BoardRequest) {
        val boardEntity = BoardEntity(
            title = request.title,
            content = request.content
        )

        boardRepository.save(boardEntity)
    }
}