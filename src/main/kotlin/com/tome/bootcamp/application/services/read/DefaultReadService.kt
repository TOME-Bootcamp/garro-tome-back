package com.tome.bootcamp.application.services.read

import com.tome.bootcamp.application.services.converter.MultipleConverter
import com.tome.bootcamp.domain.models.repositories.Repository
import com.tome.bootcamp.domain.services.BaseConverter

open class DefaultReadService<IdType, OutputDTO, Model>(
    private val repository: Repository<IdType, Model>,
    private val modelConverter: BaseConverter<Model, OutputDTO>,
    private val multipleModelConverter: MultipleConverter<Model, OutputDTO> = MultipleConverter(modelConverter),
) : ReadService<IdType, OutputDTO> {
    override fun readById(id: IdType): OutputDTO? {
        val modelElement: Model? = repository.findById(id)
        return modelElement?.let { modelConverter.convert(it) }
    }

    override fun readAll(): Collection<OutputDTO> {
        val modelElements: Collection<Model> = repository.findAll()
        return multipleModelConverter.convert(modelElements)
    }
}
