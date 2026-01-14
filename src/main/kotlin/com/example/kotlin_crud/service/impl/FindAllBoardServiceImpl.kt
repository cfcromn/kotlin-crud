package com.example.kotlin_crud.service.impl

import com.example.kotlin_crud.dto.response.FindBoardResponse
import com.example.kotlin_crud.repostiroy.BoardRepository
import com.example.kotlin_crud.service.FindAllBoardService
import jakarta.transaction.Transactional
import org.springframework.stereotype.Service

@Service
class FindAllBoardServiceImpl(
    private val boardRepository: BoardRepository
) : FindAllBoardService {

    @Transactional
    override fun execute(): List<FindBoardResponse> {
        return boardRepository.findAll().map { board ->
            FindBoardResponse(
                id = requireNotNull(board.id),
                title = board.title,
                content = board.content,
                createdAt = board.createdAt,
                updatedAt = board.updatedAt
            )
        }
    }
}
