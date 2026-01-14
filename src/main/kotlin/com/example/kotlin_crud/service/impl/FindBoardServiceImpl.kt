package com.example.kotlin_crud.service.impl

import com.example.kotlin_crud.dto.response.FindBoardResponse
import com.example.kotlin_crud.repostiroy.BoardRepository
import com.example.kotlin_crud.service.FindBoardService
import jakarta.persistence.EntityNotFoundException
import jakarta.transaction.Transactional
import org.springframework.stereotype.Service

@Service
class FindBoardServiceImpl(
    private val boardRepository: BoardRepository
) : FindBoardService {

    @Transactional
    override fun execute(boardId: Long): FindBoardResponse {
        val board = boardRepository.findById(boardId)
            .orElseThrow { EntityNotFoundException("Board not found. id=$boardId") }

        return FindBoardResponse(
            id = requireNotNull(board.id),
            title = board.title,
            content = board.content,
            createdAt = board.createdAt,
            updatedAt = board.updatedAt
        )
    }
}