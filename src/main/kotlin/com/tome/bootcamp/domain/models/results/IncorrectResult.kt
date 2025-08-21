package com.tome.bootcamp.domain.models.results

data class IncorrectResult<T>(
    val errorMessage: String,
) : Result<T> {
    override fun isSuccess(): Boolean = false
}
