package com.tome.bootcamp.application.services.converter.dto.base

interface BaseDtoConverter<F, T> {
    fun convert(dto: F): T
}
