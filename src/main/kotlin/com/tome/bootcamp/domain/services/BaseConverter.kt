package com.tome.bootcamp.domain.services

interface BaseConverter<F, T> {
    fun convert(original: F): T
}
