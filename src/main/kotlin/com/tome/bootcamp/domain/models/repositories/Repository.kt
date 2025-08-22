package com.tome.bootcamp.domain.models.repositories

interface Repository<IdType, Model> {
    fun save(entity: Model): Model

    fun findById(id: IdType): Model?

    fun findAll(): Collection<Model>

    fun deleteById(id: IdType)
}
