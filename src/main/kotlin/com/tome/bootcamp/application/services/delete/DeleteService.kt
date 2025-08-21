package com.tome.bootcamp.application.services.delete

import com.tome.bootcamp.domain.models.results.Result

interface DeleteService<OutputDTO> {
    fun delete(id: Long): Result<OutputDTO>
}
