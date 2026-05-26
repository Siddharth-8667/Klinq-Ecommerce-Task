package com.example.klinqtask.data.model

data class ProductResponse(
    val status: Int,
    val message: String,
    val data: ProductData
)

data class ProductData(

    val id: String,
    val sku: String,
    val name: String,
    val brand_name: String,
    val price: String,
    val final_price: String,
    val description: String,
    val images: List<String>,
    val configurable_option: List<ConfigurableOption>
)