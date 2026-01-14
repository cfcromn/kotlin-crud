package com.example.kotlin_crud.repostiroy

import com.example.kotlin_crud.entity.BoardEntity
import org.springframework.data.jpa.repository.JpaRepository

interface BoardRepository : JpaRepository<BoardEntity, Long> {
}