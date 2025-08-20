package com.tome.bootcamp.domain.model.results

data class IncorrectResult(
    val errorMessage: String,
) : Result {
    override fun isSuccess(): Boolean = false
}
