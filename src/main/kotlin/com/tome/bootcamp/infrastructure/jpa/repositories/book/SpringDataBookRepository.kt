package com.tome.bootcamp.infrastructure.jpa.repositories.book

import com.tome.bootcamp.infrastructure.jpa.BookEntity
import com.tome.bootcamp.infrastructure.jpa.TagEntity
import org.springframework.data.jpa.repository.JpaRepository

interface SpringDataBookRepository : JpaRepository<BookEntity, Long> {
    fun findByAuthorId(authorId: Long): Collection<BookEntity>

    fun findByPublisherId(publisherId: Long): Collection<BookEntity>

    fun findByTags(tags: Collection<TagEntity>): Collection<BookEntity>
}
