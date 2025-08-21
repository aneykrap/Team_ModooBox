package com.modoo.domain.model

sealed class UploadResult {
    data class Success(val result: ShipmentExtractResult) : UploadResult()
    data class Failure(val error: ShipmentUploadError) : UploadResult()
}

data class ShipmentExtractResult(
    val shipmentId: Int,
    val orderNumber: String,
    val shippingAddress: String,
    val shippedDate: String,
    val message: String
)

data class ShipmentUploadError(
    val code: String,
    val message: String
)