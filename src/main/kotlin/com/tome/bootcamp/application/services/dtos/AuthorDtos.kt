package com.tome.bootcamp.application.services.dtos

// Output DTOs
data class ReadAuthorDto(
    val id: Long,
    val name: String,
    val surname: String,
    val bookIds: Set<Long> = emptySet(),
)

// Input DTOs
data class CreateAuthorDto(
    val name: String,
    val surname: String,
)

data class UpdateAuthorDto(
    val name: String? = null,
    val surname: String? = null,
)
