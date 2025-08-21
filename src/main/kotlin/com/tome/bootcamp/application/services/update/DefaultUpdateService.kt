package com.tome.bootcamp.application.services.update

import com.tome.bootcamp.application.services.read.ReadService
import com.tome.bootcamp.domain.models.repositories.Repository
import com.tome.bootcamp.domain.models.results.CorrectResult
import com.tome.bootcamp.domain.models.results.IncorrectResult
import com.tome.bootcamp.domain.models.results.Result
import com.tome.bootcamp.domain.services.BaseConverter
import com.tome.bootcamp.domain.services.UpdateConverter

class DefaultUpdateService<InputDTO, OutputDTO, Model>(
    private val repository: Repository<Model>,
    private val readDtoConverter: BaseConverter<OutputDTO, Model>,
    private val updateDtoConverter: UpdateConverter<InputDTO, Model>,
    private val modelConverter: BaseConverter<Model, OutputDTO>,
    private val readService: ReadService<OutputDTO>,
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
