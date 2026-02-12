package com.example.examendamiaaaan.data.remote

import com.example.examendamiaaaan.data.model.ProductResponse
import retrofit2.http.GET


interface ProductApi {

    @GET("api/products")
    suspend fun getProducts(): ProductResponse
}