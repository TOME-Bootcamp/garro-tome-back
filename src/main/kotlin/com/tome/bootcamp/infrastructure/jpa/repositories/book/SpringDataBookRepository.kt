package com.tome.bootcamp.infrastructure.jpa.repositories.book

import com.tome.bootcamp.infrastructure.jpa.entities.BookEntity
import com.tome.bootcamp.infrastructure.jpa.entities.TagEntity
import org.springframework.data.jpa.repository.JpaRepository

interface SpringDataBookRepository : JpaRepository<BookEntity, Long> {
    fun findByAuthorId(authorId: Long): Collection<BookEntity>

    fun findByPublisherId(publisherId: Long): Collection<BookEntity>

    fun findByTags(tags: Collection<TagEntity>): Collection<BookEntity>

    fun findByTitleContainingIgnoreCase(titleContainingIgnoreCase: String): Collection<BookEntity>

    fun findByAuthorNameContainingIgnoreCase(authorNameContainingIgnoreCase: String): Collection<BookEntity>

    fun findByAuthorSurnameContainingIgnoreCase(authorSurname: String): Collection<BookEntity>

    fun findByIsbnContainingIgnoreCase(isbnContainingIgnoreCase: String): Collection<BookEntity>
}
