package com.tome.bootcamp.domain.model.repositories

interface Repository<T> {
    fun save(entity: T): T?

    fun findById(id: Long): T?

    fun findAll(): Set<T>

    fun deleteById(id: Long)
}
