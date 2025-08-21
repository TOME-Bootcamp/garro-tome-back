package com.tome.bootcamp.application.services.delete

import com.tome.bootcamp.domain.models.repositories.Repository
import com.tome.bootcamp.domain.models.results.CorrectResult
import com.tome.bootcamp.domain.models.results.IncorrectResult
import com.tome.bootcamp.domain.models.results.Result

data class DefaultDeleteService<M>(
    val repository: Repository<M>,
) : DeleteService<Long> {
    override fun delete(id: Long): Result<Long> {
        try {
            repository.deleteById(id)
            return CorrectResult<Long>(id)
        } catch (ex: Exception) {
            return IncorrectResult(ex.message.toString())
        }
    }
}
