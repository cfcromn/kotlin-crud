package com.example.kotlin_crud.service.impl

import com.example.kotlin_crud.dto.request.BoardRequest
import com.example.kotlin_crud.repostiroy.BoardRepository
import com.example.kotlin_crud.service.UpdateBoardService
import jakarta.persistence.EntityNotFoundException
import jakarta.transaction.Transactional
import org.springframework.stereotype.Service

@Service
class UpdateBoardServiceImpl(
    private val boardRepository: BoardRepository
) : UpdateBoardService {

    @Transactional
    override fun execute(boardId: Long, request: BoardRequest) {
        val board = boardRepository.findById(boardId)
            .orElseThrow { EntityNotFoundException("Board not found. id=$boardId") }

        board.updateBoard(request.title, request.content)
    }
}