package com.tome.bootcamp.application.services.dtos

// Output DTOs
data class ReadTagDto(
    val id: Long,
    val name: String,
    val bookIds: Set<Long> = emptySet(),
)

// Input DTOs
data class CreateTagDto(
    val name: String,
)

data class UpdateTagDto(
    val name: String? = null,
)
