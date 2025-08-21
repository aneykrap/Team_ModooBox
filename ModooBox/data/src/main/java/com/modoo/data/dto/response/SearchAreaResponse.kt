package com.modoo.data.dto.response

import com.modoo.domain.model.SearchArea
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SearchAreaResponse(
    @SerialName("id") val id: Int,
    @SerialName("name") val name: String
){
    fun toDomain(): SearchArea = SearchArea(
        id = id,
        name = name
    )
}