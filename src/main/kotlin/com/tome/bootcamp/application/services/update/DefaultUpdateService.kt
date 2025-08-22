package com.tome.bootcamp.application.services.update

import com.tome.bootcamp.application.services.read.ReadService
import com.tome.bootcamp.domain.models.repositories.Repository
import com.tome.bootcamp.domain.services.BaseConverter
import com.tome.bootcamp.domain.services.UpdateConverter

class DefaultUpdateService<IdType, InputDTO, OutputDTO, Model>(
    private val repository: Repository<IdType, Model>,
    private val readDtoConverter: BaseConverter<OutputDTO, Model>,
    private val updateDtoConverter: UpdateConverter<InputDTO, Model>,
    private val modelConverter: BaseConverter<Model, OutputDTO>,
    private val readService: ReadService<IdType, OutputDTO>,
) : UpdateService<IdType, InputDTO, OutputDTO> {
    override fun update(
        id: IdType,
        entity: InputDTO,
    ): OutputDTO {
        val readResult = readService.readById(id) ?: throw NoSuchElementException("Not found element with id: $id")
        val updatedModelEntity: Model = updateDtoConverter.convert(dto = entity, readDtoConverter.convert(readResult))
        val savedModelEntity: Model = repository.save(updatedModelEntity) ?: throw NoSuchElementException("No element returned from update")
        return modelConverter.convert(savedModelEntity)
    }
}
