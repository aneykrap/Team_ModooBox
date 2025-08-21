package com.modoo.data.dto.response

import com.modoo.domain.model.AreaInfo
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class InterestAreaResponse(
    @SerialName("count") val count: Int,
    @SerialName("interests") val interests: List<AreaInfoResponse>
)

@Serializable
data class AreaInfoResponse(
    @SerialName("region_id") val regionId: Int,
    @SerialName("region_name") val regionName: String
) {
    fun toDomain(): AreaInfo = AreaInfo(
        region_id = regionId,
        region_name = regionName
    )
}