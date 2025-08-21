package com.tome.bootcamp.domain.models.repositories

interface Repository<T> {
    fun save(entity: T): T?

    fun findById(id: Long): T?

    fun findAll(): Collection<T>

    fun deleteById(id: Long)
}
