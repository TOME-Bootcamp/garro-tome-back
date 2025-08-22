package com.tome.bootcamp.domain.models.tag

data class Tag(
    val id: Long? = null,
    val name: String,
    val bookIds: Set<Long> = emptySet(),
)
