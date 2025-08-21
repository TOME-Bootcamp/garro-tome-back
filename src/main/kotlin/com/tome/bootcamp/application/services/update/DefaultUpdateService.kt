package com.tome.bootcamp.application.services.update

import com.tome.bootcamp.application.services.converter.dto.base.BaseDtoConverter
import com.tome.bootcamp.application.services.converter.dto.update.UpdateDtoConverter
import com.tome.bootcamp.application.services.converter.model.ModelConverter
import com.tome.bootcamp.application.services.read.ReadService
import com.tome.bootcamp.domain.model.repositories.Repository
import com.tome.bootcamp.domain.model.results.CorrectResult
import com.tome.bootcamp.domain.model.results.IncorrectResult
import com.tome.bootcamp.domain.model.results.Result

data class DefaultUpdateService<InputDTO, OutputDTO, Model>(
    val repository: Repository<Model>,
    val readDtoConverter: BaseDtoConverter<OutputDTO, Model>,
    val updateDtoConverter: UpdateDtoConverter<InputDTO, Model>,
    val modelConverter: ModelConverter<Model, OutputDTO>,
    val readService: ReadService<OutputDTO>,
) : UpdateService<InputDTO, OutputDTO> {
    override fun update(
        id: Long,
        entity: InputDTO,
    ): Result<OutputDTO> {
        return try {
            val readResult = readService.readById(id)
            if (!readResult.isSuccess()) return readResult
            val readDto: OutputDTO = (readResult as CorrectResult<OutputDTO>).result
            val updatedModelEntity: Model = updateDtoConverter.convert(dto = entity, readDtoConverter.convert(readDto))
            val savedModelEntity: Model? = repository.save(updatedModelEntity)
            if (savedModelEntity != null) {
                CorrectResult<OutputDTO>(modelConverter.convert(savedModelEntity))
            } else {
                IncorrectResult("Result of saving updated model was null.")
            }
        } catch (exception: Exception) {
            IncorrectResult(exception.message.toString())
        }
    }
}
