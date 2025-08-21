package com.tome.bootcamp.domain.models.results

data class CorrectResult<T>(
    val result: T,
) : Result<T> {
    override fun isSuccess(): Boolean = true
}
