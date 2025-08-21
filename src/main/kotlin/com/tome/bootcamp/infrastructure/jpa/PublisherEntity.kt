package com.tome.bootcamp.infrastructure.jpa

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.OneToMany

@Entity
data class PublisherEntity(
    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    val id: Long? = null,
    val name: String,
) {
    @OneToMany(mappedBy = "publisher")
    val books: Set<BookEntity> = emptySet()
}
