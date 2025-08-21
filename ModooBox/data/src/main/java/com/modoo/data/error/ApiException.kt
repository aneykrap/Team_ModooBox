package com.modoo.data.error

class ApiException(
    val code: String,
    override val message: String
) : Exception(message)
