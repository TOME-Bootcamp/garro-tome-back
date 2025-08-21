package com.tome.bootcamp.application.services.create

import com.tome.bootcamp.application.services.converter.dto.base.BaseDtoConverter
import com.tome.bootcamp.application.services.converter.model.ModelConverter
import com.tome.bootcamp.domain.model.repositories.Repository
import com.tome.bootcamp.domain.model.results.CorrectResult
import com.tome.bootcamp.domain.model.results.IncorrectResult
import com.tome.bootcamp.domain.model.results.Result

data class DefaultCreateService<InputDTO, OutputDTO, Model>(
    val repository: Repository<Model>,
    val createDtoConverter: BaseDtoConverter<InputDTO, Model>,
    val modelConverter: ModelConverter<Model, OutputDTO>,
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
