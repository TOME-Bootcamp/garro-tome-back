package com.tome.bootcamp.domain.models.repositories

import com.tome.bootcamp.domain.models.tag.Tag

interface TagRepository : Repository<Tag> {
    fun findBooks(id: Long): Collection<Tag>
}
