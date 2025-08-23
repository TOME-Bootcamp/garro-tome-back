package com.tome.bootcamp.infrastructure.jpa.repositories.author

import com.tome.bootcamp.infrastructure.jpa.entities.AuthorEntity
import org.springframework.data.jpa.repository.JpaRepository

interface SpringDataAuthorRepository : JpaRepository<AuthorEntity, Long> {
    fun findByNameAndSurname(
        name: String,
        surname: String,
    ): AuthorEntity?
}
