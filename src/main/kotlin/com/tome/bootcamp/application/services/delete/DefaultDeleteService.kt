package com.tome.bootcamp.application.services.delete

import com.tome.bootcamp.domain.models.repositories.Repository

class DefaultDeleteService<M>(
    private val repository: Repository<M>,
) : DeleteService<Long> {
    override fun delete(id: Long): Long {
        repository.deleteById(id)
        return id
    }
}
