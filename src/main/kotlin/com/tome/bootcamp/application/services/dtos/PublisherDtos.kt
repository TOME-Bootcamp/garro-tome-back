package com.tome.bootcamp.application.services.dtos

// Output DTOs
data class ReadPublisherDto(
    val id: Long,
    val name: String,
    val bookIds: Set<Long> = emptySet(),
)

// Input DTOs
data class CreatePublisherDto(
    val name: String,
)

data class UpdatePublisherDto(
    val name: String? = null,
)
