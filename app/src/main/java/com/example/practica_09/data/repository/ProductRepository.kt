package com.example.practica_09.data.repository

import com.example.practica_09.data.model.Category
import com.example.practica_09.data.model.Product
import com.example.practica_09.data.model.ProductResponse
import com.example.practica_09.data.network.ProductApiService

interface ProductRepository {
    suspend fun getProducts(): ProductResponse
    suspend fun getProductDetail(id: Int): Product
    suspend fun getCategories(): List<Category>
    suspend fun getProductsByCategory(category: String): ProductResponse
}

class DefaultProductRepository(
    private val apiService: ProductApiService
) : ProductRepository {
    override suspend fun getProducts() = apiService.getProducts()
    override suspend fun getProductDetail(id: Int) = apiService.getProductDetail(id)
    override suspend fun getCategories() = apiService.getCategories()
    override suspend fun getProductsByCategory(category: String) = apiService.getProductsByCategory(category)
}
