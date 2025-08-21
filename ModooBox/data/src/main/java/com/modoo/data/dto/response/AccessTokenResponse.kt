package com.modoo.data.dto.response

import com.modoo.domain.model.AccessTokenResponse as DomainAccessTokenResponse

fun AccessTokenResponse.toDomain(): DomainAccessTokenResponse {
    return DomainAccessTokenResponse(
        accessToken = accessToken,
        message = message
    )
}

data class AccessTokenResponse(
    val accessToken: String,
    val message: String
)

