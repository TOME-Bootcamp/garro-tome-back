package com.tome.bootcamp.application.services.converter.dto.create

interface CreateDtoConverter<F, T> {
    fun convert(dto: F): T
}
