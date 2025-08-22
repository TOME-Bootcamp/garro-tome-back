package com.tome.bootcamp.application.services.create

import com.tome.bootcamp.domain.models.repositories.Repository
import com.tome.bootcamp.domain.services.BaseConverter

class DefaultCreateService<IdType, InputDTO, OutputDTO, Model>(
    private val repository: Repository<IdType, Model>,
    private val createDtoConverter: BaseConverter<InputDTO, Model>,
    private val modelConverter: BaseConverter<Model, OutputDTO>,
) : CreateService<InputDTO, OutputDTO> {
    override fun create(dtoEntity: InputDTO): OutputDTO {
        val modelEntity: Model = repository.save(createDtoConverter.convert(dtoEntity))
        return modelConverter.convert(modelEntity)
    }
}
