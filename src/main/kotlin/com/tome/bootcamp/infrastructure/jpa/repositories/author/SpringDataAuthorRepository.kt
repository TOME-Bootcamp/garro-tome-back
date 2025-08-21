package com.tome.bootcamp.infrastructure.jpa.repositories.author

import com.tome.bootcamp.infrastructure.jpa.AuthorEntity
import org.springframework.data.jpa.repository.JpaRepository

interface SpringDataAuthorRepository : JpaRepository<AuthorEntity, Long>
