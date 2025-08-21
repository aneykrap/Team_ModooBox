package com.modoo.domain.model

data class RefreshToken(
    val accessToken: String,
    val refreshToken: String
)
