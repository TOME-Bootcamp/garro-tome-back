package com.tome.bootcamp.application.services.create

import com.tome.bootcamp.domain.models.repositories.Repository
import com.tome.bootcamp.domain.models.results.CorrectResult
import com.tome.bootcamp.domain.models.results.IncorrectResult
import com.tome.bootcamp.domain.models.results.Result
import com.tome.bootcamp.domain.services.BaseConverter

data class DefaultCreateService<InputDTO, OutputDTO, Model>(
    val repository: Repository<Model>,
    val createDtoConverter: BaseConverter<InputDTO, Model>,
    val modelConverter: BaseConverter<Model, OutputDTO>,
) : CreateService<InputDTO, OutputDTO> {
    override fun create(dtoEntity: InputDTO): Result<OutputDTO> {
        try {
            val modelEntity: Model? = repository.save(createDtoConverter.convert(dtoEntity))
            return if (modelEntity != null) {
                CorrectResult<OutputDTO>(modelConverter.convert(modelEntity))
            } else {
                IncorrectResult("Saving returned a null value")
            }
        } catch (exception: Exception) {
            return IncorrectResult(exception.message.toString())
        }
    }
}
