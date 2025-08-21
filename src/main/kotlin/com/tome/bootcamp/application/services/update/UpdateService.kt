package com.tome.bootcamp.application.services.update

import com.tome.bootcamp.domain.models.results.Result

interface UpdateService<InputDTO, OutputDTO> {
    fun update(
        id: Long,
        entity: InputDTO,
    ): Result<OutputDTO>
}
