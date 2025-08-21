package com.tome.bootcamp.infrastructure.jpa

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.ManyToMany

@Entity
data class TagEntity(
    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    val id: Long? = null,
    val name: String,
) {
    @ManyToMany(mappedBy = "tags")
    val books: Set<BookEntity> = emptySet()
}
