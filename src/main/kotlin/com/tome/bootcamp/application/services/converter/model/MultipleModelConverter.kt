package com.tome.bootcamp.application.services.converter.model

class MultipleModelConverter<F, T>(
    val singularModelConverter: ModelConverter<F, T>,
) : ModelConverter<Collection<F>, Collection<T>> {
    override fun convert(element: Collection<F>): Collection<T> = element.map(singularModelConverter::convert)
}
