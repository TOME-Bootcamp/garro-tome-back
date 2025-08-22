package com.tome.bootcamp.domain.models.repositories

import com.tome.bootcamp.domain.models.book.Book
import com.tome.bootcamp.domain.models.tag.Tag

interface TagRepository<IdType> : Repository<IdType, Tag> {
    fun findBooks(tags: Collection<Tag>): Collection<Book>
}
