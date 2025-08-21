package com.tome.bootcamp.application.services.converter

import com.tome.bootcamp.domain.services.BaseConverter

class MultipleConverter<F, T>(
    val singularModelConverter: BaseConverter<F, T>,
) : BaseConverter<Collection<F>, Collection<T>> {
    override fun convert(dto: Collection<F>): Collection<T> = dto.map(singularModelConverter::convert)
}
