package com.tome.bootcamp.application.services.converter

import com.tome.bootcamp.domain.services.BaseConverter

class MultipleConverter<F, T>(
    val singularModelConverter: BaseConverter<F, T>,
) : BaseConverter<Collection<F>, Collection<T>> {
    override fun convert(original: Collection<F>): Collection<T> = original.map(singularModelConverter::convert)
}
