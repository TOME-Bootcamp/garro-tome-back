package com.tome.bootcamp.domain.services

interface UpdateConverter<F, T> {
    fun convert(
        dto: F,
        original: T,
    ): T
}
