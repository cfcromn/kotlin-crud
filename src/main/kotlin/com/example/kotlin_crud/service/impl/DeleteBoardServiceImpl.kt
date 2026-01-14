package com.example.kotlin_crud.service.impl

import com.example.kotlin_crud.repostiroy.BoardRepository
import com.example.kotlin_crud.service.DeleteBoardService
import jakarta.persistence.EntityNotFoundException
import jakarta.transaction.Transactional
import org.springframework.stereotype.Service

@Service
class DeleteBoardServiceImpl(
    private val boardRepository: BoardRepository
) : DeleteBoardService {

    @Transactional
    override fun execute(boardId: Long) {
        val board = boardRepository.findById(boardId)
            .orElseThrow { EntityNotFoundException("Board not found. id=$boardId") }

        boardRepository.delete(board)
    }
}