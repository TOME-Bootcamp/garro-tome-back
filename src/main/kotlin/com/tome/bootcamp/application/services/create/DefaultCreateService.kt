package com.tome.bootcamp.application.services.create

import com.tome.bootcamp.application.services.converter.dto.create.CreateDtoConverter
import com.tome.bootcamp.application.services.converter.model.ModelConverter
import com.tome.bootcamp.domain.model.repositories.Repository
import com.tome.bootcamp.domain.model.results.CorrectResult
import com.tome.bootcamp.domain.model.results.IncorrectResult
import com.tome.bootcamp.domain.model.results.Result

data class DefaultCreateService<D, M>(
    val repository: Repository<M>,
    val createDtoConverter: CreateDtoConverter<D, M>,
    val modelConverter: ModelConverter<M, D>,
) : CreateService<D> {
    override fun create(dtoEntity: D): Result {
        try {
            val modelEntity: M? = repository.save(createDtoConverter.convert(dtoEntity))
            return if (modelEntity != null) {
                CorrectResult<D>(modelConverter.convert(modelEntity))
            } else {
                IncorrectResult("Saving returned a null value")
            }
        } catch (exception: Exception) {
            return IncorrectResult(exception.message.toString())
        }
    }
}
