package com.example.klinqtask.data.repository

import com.example.klinqtask.data.api.RetrofitClient

class ProductRepository {

    suspend fun getProductDetails() =
        RetrofitClient.apiService.getProductDetails()
}