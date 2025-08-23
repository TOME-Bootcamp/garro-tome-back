package com.tome.bootcamp.infrastructure.jpa.repositories.tag

import com.tome.bootcamp.infrastructure.jpa.entities.TagEntity
import org.springframework.data.jpa.repository.JpaRepository

interface SpringDataTagRepository : JpaRepository<TagEntity, Long> {
    fun findByName(name: String): TagEntity?
}
