package com.tome.bootcamp.application.services.delete

import com.tome.bootcamp.domain.models.repositories.Repository
import com.tome.bootcamp.domain.models.results.CorrectResult
import com.tome.bootcamp.domain.models.results.IncorrectResult
import com.tome.bootcamp.domain.models.results.Result

class DefaultDeleteService<M>(
    private val repository: Repository<M>,
) : DeleteService<Long> {
    override fun delete(id: Long): Result<Long> =
        try {
            repository.deleteById(id)
            CorrectResult<Long>(id)
        } catch (ex: Exception) {
            IncorrectResult(ex.message.toString())
        }
}
