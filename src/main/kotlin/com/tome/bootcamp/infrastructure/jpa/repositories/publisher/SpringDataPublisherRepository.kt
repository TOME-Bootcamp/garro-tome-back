package com.tome.bootcamp.infrastructure.jpa.repositories.publisher

import com.tome.bootcamp.infrastructure.jpa.PublisherEntity
import org.springframework.data.jpa.repository.JpaRepository

interface SpringDataPublisherRepository : JpaRepository<PublisherEntity, Long>
