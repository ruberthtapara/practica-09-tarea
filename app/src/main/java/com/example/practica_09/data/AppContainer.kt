package com.example.practica_09.data

import com.example.practica_09.data.network.ProductApiService
import com.example.practica_09.data.repository.DefaultProductRepository
import com.example.practica_09.data.repository.ProductRepository
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

interface AppContainer {
    val productRepository: ProductRepository
}
class DefaultAppContainer : AppContainer {
    private val baseUrl = "https://dummyjson.com/"
    private val retrofit: Retrofit = Retrofit.Builder()
        .addConverterFactory(GsonConverterFactory.create())
        .baseUrl(baseUrl)
        .build()
    private val retrofitService: ProductApiService by lazy {
        retrofit.create(ProductApiService::class.java)
    }
    override val productRepository: ProductRepository by lazy {
        DefaultProductRepository(retrofitService)
    }
}
