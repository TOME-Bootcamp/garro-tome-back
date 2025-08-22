package com.tome.bootcamp.application.services.read

import com.tome.bootcamp.application.services.converter.MultipleConverter
import com.tome.bootcamp.domain.models.repositories.Repository
import com.tome.bootcamp.domain.services.BaseConverter

class DefaultReadService<OutputDTO, Model>(
    private val repository: Repository<Model>,
    private val modelConverter: BaseConverter<Model, OutputDTO>,
    private val multipleModelConverter: MultipleConverter<Model, OutputDTO> = MultipleConverter(modelConverter),
) : ReadService<Long, OutputDTO> {
    override fun readById(id: Long): OutputDTO? {
        val modelElement: Model? = repository.findById(id)
        return modelElement?.let { modelConverter.convert(it) }
    }

    override fun readAll(): Collection<OutputDTO> {
        val modelElements: Collection<Model> = repository.findAll()
        return multipleModelConverter.convert(modelElements)
    }
}
