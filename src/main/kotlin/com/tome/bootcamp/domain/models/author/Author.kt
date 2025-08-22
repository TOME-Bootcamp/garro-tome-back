package com.tome.bootcamp.domain.models.author

data class Author(
    val id: Long? = null,
    val name: String,
    val surname: String,
    private val bookIds: Set<Long> = emptySet(),
)
