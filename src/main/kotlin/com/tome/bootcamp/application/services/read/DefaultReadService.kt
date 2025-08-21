package com.tome.bootcamp.application.services.read

import com.tome.bootcamp.application.services.converter.model.ModelConverter
import com.tome.bootcamp.application.services.converter.model.MultipleModelConverter
import com.tome.bootcamp.domain.model.repositories.Repository
import com.tome.bootcamp.domain.model.results.CorrectResult
import com.tome.bootcamp.domain.model.results.IncorrectResult
import com.tome.bootcamp.domain.model.results.Result

data class DefaultReadService<OutputDTO, Model>(
    val repository: Repository<Model>,
    val modelConverter: ModelConverter<Model, OutputDTO>,
    val multipleModelConverter: MultipleModelConverter<Model, OutputDTO> = MultipleModelConverter(modelConverter),
) : ReadService<OutputDTO> {
    override fun readById(id: Long): Result<OutputDTO> =
        try {
            val modelElement: Model? = repository.findById(id)
            if (modelElement != null) {
                CorrectResult<OutputDTO>(modelConverter.convert(modelElement))
            } else {
                IncorrectResult("Find returned null value")
            }
        } catch (ex: Exception) {
            IncorrectResult(ex.message.toString())
        }

    override fun readAll(): Result<Collection<OutputDTO>> {
        try {
            val modelElements: Collection<Model> = repository.findAll()
            return CorrectResult<Collection<OutputDTO>>(multipleModelConverter.convert(modelElements))
        } catch (ex: Exception) {
            return IncorrectResult(ex.message.toString())
        }
    }
}
