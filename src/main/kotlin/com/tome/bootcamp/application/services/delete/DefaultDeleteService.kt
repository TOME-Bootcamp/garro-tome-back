package com.tome.bootcamp.application.services.delete

import com.tome.bootcamp.domain.models.repositories.Repository

class DefaultDeleteService<IdType, Model>(
    private val repository: Repository<IdType, Model>,
) : DeleteService<IdType> {
    override fun delete(id: IdType): IdType {
        repository.deleteById(id)
        return id
    }
}
