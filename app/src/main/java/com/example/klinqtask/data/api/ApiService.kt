package com.example.klinqtask.data.api

import com.example.klinqtask.data.model.ProductResponse
import retrofit2.Response
import retrofit2.http.GET

interface ApiService {

    @GET("rest/V1/productdetails/6701/253620?lang=en&store=KWD")
    suspend fun getProductDetails(): Response<ProductResponse>
}