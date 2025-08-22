package com.tome.bootcamp.infrastructure.jpa.config.converters

import com.tome.bootcamp.domain.services.BaseConverter
import com.tome.bootcamp.domain.services.UpdateConverter

interface ConverterConfig<CreateDTO, ReadDTO, UpdateDTO, Model, Entity> {
    fun createDtoConverter(): BaseConverter<CreateDTO, Model>

    fun readDtoConverter(): BaseConverter<ReadDTO, Model>

    fun updateDtoConverter(): UpdateConverter<UpdateDTO, Model>

    fun modelConverter(): BaseConverter<Model, ReadDTO>

    fun toDomainConverter(): BaseConverter<Entity, Model>

    fun toDbConverter(): BaseConverter<Model, Entity>
}
