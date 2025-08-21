package com.tome.bootcamp.application.services.create

import com.tome.bootcamp.domain.models.repositories.Repository
import com.tome.bootcamp.domain.models.results.CorrectResult
import com.tome.bootcamp.domain.models.results.IncorrectResult
import com.tome.bootcamp.domain.models.results.Result
import com.tome.bootcamp.domain.services.BaseConverter

class DefaultCreateService<InputDTO, OutputDTO, Model>(
    private val repository: Repository<Model>,
    private val createDtoConverter: BaseConverter<InputDTO, Model>,
    private val modelConverter: BaseConverter<Model, OutputDTO>,
) : CreateService<InputDTO, OutputDTO> {
    override fun create(dtoEntity: InputDTO): Result<OutputDTO> =
        try {
            val modelEntity: Model? = repository.save(createDtoConverter.convert(dtoEntity))
            if (modelEntity != null) {
                CorrectResult<OutputDTO>(modelConverter.convert(modelEntity))
            } else {
                IncorrectResult("Saving returned a null value")
            }
        } catch (exception: Exception) {
            IncorrectResult(exception.message ?: "Unknown error")
        }
}
