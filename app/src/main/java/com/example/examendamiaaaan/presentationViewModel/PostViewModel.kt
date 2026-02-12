package com.example.examendamiaaaan.presentationViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import com.example.examendamiaaaan.data.model.Product
import com.example.examendamiaaaan.data.repository.ProductRepository

class ProductViewModel : ViewModel() {


    private val repository = ProductRepository()


    var productList by mutableStateOf<List<Product>>(emptyList())
        private set


    var isLoading by mutableStateOf(true)
        private set


    var errorMessage by mutableStateOf<String?>(null)
        private set


    init {
        fetchProducts()
    }

    private fun fetchProducts() {
        viewModelScope.launch {
            try {
                productList = repository.getProducts()
                errorMessage = null
            } catch (e: Exception) {
                errorMessage = "Error al cargar productos: ${e.message}"
            } finally {
                isLoading = false
            }
        }
    }
}