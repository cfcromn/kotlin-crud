package com.example.kotlin_crud.controller

import com.example.kotlin_crud.dto.request.BoardRequest
import com.example.kotlin_crud.dto.response.FindBoardResponse
import com.example.kotlin_crud.service.CreateBoardService
import com.example.kotlin_crud.service.DeleteBoardService
import com.example.kotlin_crud.service.FindAllBoardService
import com.example.kotlin_crud.service.FindBoardService
import com.example.kotlin_crud.service.UpdateBoardService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/board")
class BoardController(
    private val createBoardService: CreateBoardService,
    private val deleteBoardService: DeleteBoardService,
    private val findBoardService: FindBoardService,
    private val findAllBoardService: FindAllBoardService,
    private val updateBoardService: UpdateBoardService
) {
    @PostMapping
    fun create(
        @RequestBody createBoardRequest: BoardRequest,
    ): ResponseEntity<Unit> {
        createBoardService.execute(createBoardRequest)
        return ResponseEntity.status(HttpStatus.CREATED).build()
    }

    @DeleteMapping("/{boardId}")
    fun delete(
        @PathVariable boardId: Long,
    ): ResponseEntity<Unit> {
        deleteBoardService.execute(boardId)
        return ResponseEntity.noContent().build()
    }

    @GetMapping("/{boardId}")
    fun findBoard(@PathVariable("boardId") boardId: Long): ResponseEntity<FindBoardResponse> =
        findBoardService.execute(boardId).let {
            ResponseEntity.ok(it)
    }

    @GetMapping("/all")
    fun findAll() : ResponseEntity<List<FindBoardResponse>> =
        findAllBoardService.execute().let{
            ResponseEntity.ok(it)
    }

    @PatchMapping("/update/{boardId}")
    fun updateBoard(@PathVariable("boardId") boardId: Long,@RequestBody request: BoardRequest): ResponseEntity<Unit> {
        updateBoardService.execute(boardId, request)
        return ResponseEntity.ok().build()
    }
}