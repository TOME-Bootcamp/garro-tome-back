package com.tome.bootcamp.domain.models.publisher

data class Publisher(
    val id: Long? = null,
    val name: String,
    val bookIds: Set<Long> = emptySet(),
)
