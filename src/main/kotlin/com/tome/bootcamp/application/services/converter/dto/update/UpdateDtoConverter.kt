package com.tome.bootcamp.application.services.converter.dto.update

interface UpdateDtoConverter<F, T> {
    fun convert(
        dto: F,
        original: T,
    ): T
}
