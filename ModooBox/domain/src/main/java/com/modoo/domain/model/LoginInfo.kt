package com.modoo.domain.model

data class LoginInfo(
    val userId: Int,
    val nickname: String,
    val accessToken: String,
    val refreshToken: String,
    val hasInterestRegion: Boolean,
    val message: String
)