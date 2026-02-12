package com.example.examendamiaaaan.data.repository

import com.example.examendamiaaaan.data.model.Product
import com.example.examendamiaaaan.data.remote.RetrofitInstance

class ProductRepository {

    suspend fun getProducts(): List<Product> {
        // Hace la petición a la API y devuelve solo el array "results"
        return RetrofitInstance.api.getProducts().results
    }
}