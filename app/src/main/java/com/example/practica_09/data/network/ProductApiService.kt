package com.example.practica_09.data.network

import com.example.practica_09.data.model.Category
import com.example.practica_09.data.model.Product
import com.example.practica_09.data.model.ProductResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ProductApiService {
    @GET("products")
    suspend fun getProducts(
        @Query("limit") limit: Int = 30,
        @Query("skip") skip: Int = 0
    ): ProductResponse

    @GET("products/{id}")
    suspend fun getProductDetail(@Path("id") id: Int): Product

    @GET("products/categories")
    suspend fun getCategories(): List<Category>

    @GET("products/category/{categoryName}")
    suspend fun getProductsByCategory(@Path("categoryName") categoryName: String): ProductResponse
}
