package com.example.kotlin_crud

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.data.jpa.repository.config.EnableJpaAuditing

@SpringBootApplication
@EnableJpaAuditing
class KotlinCrudApplication

fun main(args: Array<String>) {
	runApplication<KotlinCrudApplication>(*args)
}
