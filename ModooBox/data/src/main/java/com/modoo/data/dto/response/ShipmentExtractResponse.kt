package com.modoo.data.dto.response

import com.modoo.domain.model.ShipmentExtractResult
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ShipmentExtractResponse(
    @SerialName("shipment_id") val shipmentId: Int,
    @SerialName("order_number") val orderNumber: String,
    @SerialName("shipping_address") val shippingAddress: String,
    @SerialName("shipped_date") val shippedDate: String,
    @SerialName("message") val message: String,
)

fun ShipmentExtractResponse.toDomain() = ShipmentExtractResult(
    shipmentId, orderNumber, shippingAddress, shippedDate, message
)
