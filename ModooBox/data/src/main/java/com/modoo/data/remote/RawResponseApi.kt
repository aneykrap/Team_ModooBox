package com.modoo.data.remote

import com.modoo.data.dto.response.ShipmentExtractResponse
import okhttp3.MultipartBody
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part

interface RawResponseApi {

    @Multipart
    @POST("/shipments/extract")
    suspend fun uploadShipmentImage(
        @Part image: MultipartBody.Part,
        @Part("team_id") teamId: Int
    ): ShipmentExtractResponse
}