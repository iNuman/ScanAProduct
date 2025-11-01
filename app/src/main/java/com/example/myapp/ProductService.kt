package com.example.myapp

import retrofit2.http.GET
import retrofit2.http.Path

interface ProductService {
    @GET("api/v0/product/{barcode}.json")
    suspend fun getProduct(@Path("barcode") barcode: String): ProductResponse
}
