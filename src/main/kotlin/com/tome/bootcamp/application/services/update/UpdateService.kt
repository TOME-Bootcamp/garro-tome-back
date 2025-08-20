package com.tome.bootcamp.application.services.update

import com.tome.bootcamp.domain.model.results.Result

interface UpdateService<DTO> {
    fun update(entity: DTO): Result
}
