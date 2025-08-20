package com.tome.bootcamp.application.services.converter.model

interface ModelConverter<F, T> {
    fun convert(element: F): T
}
