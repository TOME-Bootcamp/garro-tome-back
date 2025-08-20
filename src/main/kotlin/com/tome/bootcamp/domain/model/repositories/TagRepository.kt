package com.tome.bootcamp.domain.model.repositories

import com.tome.bootcamp.domain.model.tag.Tag

interface TagRepository : Repository<Tag> {
    fun findBooks(): Set<Tag>
}
