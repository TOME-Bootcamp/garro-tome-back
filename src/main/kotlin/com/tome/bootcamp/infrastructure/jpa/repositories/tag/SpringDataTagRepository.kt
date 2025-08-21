package com.tome.bootcamp.infrastructure.jpa.repositories.tag

import com.tome.bootcamp.infrastructure.jpa.TagEntity
import org.springframework.data.jpa.repository.JpaRepository

interface SpringDataTagRepository : JpaRepository<TagEntity, Long>
