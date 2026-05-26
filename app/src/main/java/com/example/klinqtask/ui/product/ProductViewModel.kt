package com.example.klinqtask.ui.product

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.klinqtask.data.model.ProductResponse
import com.example.klinqtask.data.repository.ProductRepository
import com.example.klinqtask.utils.Resource
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {

    private val repository = ProductRepository()

    val productLiveData = MutableLiveData<Resource<ProductResponse>>()

    fun getProductDetails() {

        viewModelScope.launch {

            productLiveData.postValue(Resource.Loading())

            try {

                val response = repository.getProductDetails()

                if (response.isSuccessful && response.body() != null) {

                    productLiveData.postValue(
                        Resource.Success(response.body()!!)
                    )

                } else {

                    productLiveData.postValue(
                        Resource.Error("Something went wrong")
                    )
                }

            } catch (e: Exception) {

                productLiveData.postValue(
                    Resource.Error(e.message ?: "Error")
                )
            }
        }
    }
}