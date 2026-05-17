package com.example.practica_09.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.practica_09.PokemonApplication
import com.example.practica_09.data.model.Category
import com.example.practica_09.data.model.Product
import com.example.practica_09.data.repository.ProductRepository
import kotlinx.coroutines.launch
import java.io.IOException
sealed interface ProductsUiState {
    data class Success(val products: List<Product>) : ProductsUiState
    object Error : ProductsUiState
    object Loading : ProductsUiState
}
sealed interface ProductDetailUiState {
    data class Success(val product: Product) : ProductDetailUiState
    object Error : ProductDetailUiState
    object Loading : ProductDetailUiState
}
sealed interface CategoriesUiState {
    data class Success(val categories: List<Category>) : CategoriesUiState
    object Error : CategoriesUiState
    object Loading : CategoriesUiState
}
class ProductViewModel(private val productRepository: ProductRepository) : ViewModel() {
    var productsUiState: ProductsUiState by mutableStateOf(ProductsUiState.Loading)
        private set
    var productDetailUiState: ProductDetailUiState by mutableStateOf(ProductDetailUiState.Loading)
        private set
    var categoriesUiState: CategoriesUiState by mutableStateOf(CategoriesUiState.Loading)
        private set
    var selectedCategory: String? by mutableStateOf(null)
        private set

    init {
        getCategories()
        getProducts()
    }
    fun getProducts() {
        viewModelScope.launch {
            productsUiState = ProductsUiState.Loading
            productsUiState = try {
                ProductsUiState.Success(productRepository.getProducts().products)
            } catch (e: Exception) {
                ProductsUiState.Error
            }
        }
    }
    fun getCategories() {
        viewModelScope.launch {
            categoriesUiState = CategoriesUiState.Loading
            categoriesUiState = try {
                CategoriesUiState.Success(productRepository.getCategories())
            } catch (e: Exception) {
                CategoriesUiState.Error
            }
        }
    }
    fun selectCategory(categorySlug: String?) {
        selectedCategory = categorySlug
        viewModelScope.launch {
            productsUiState = ProductsUiState.Loading
            productsUiState = try {
                if (categorySlug == null) {
                    ProductsUiState.Success(productRepository.getProducts().products)
                } else {
                    ProductsUiState.Success(productRepository.getProductsByCategory(categorySlug).products)
                }
            } catch (e: Exception) {
                ProductsUiState.Error
            }
        }
    }
    fun getProductDetail(id: Int) {
        viewModelScope.launch {
            productDetailUiState = ProductDetailUiState.Loading
            productDetailUiState = try {
                ProductDetailUiState.Success(productRepository.getProductDetail(id))
            } catch (e: Exception) {
                ProductDetailUiState.Error
            }
        }
    }
    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as PokemonApplication)
                val productRepository = application.container.productRepository
                ProductViewModel(productRepository = productRepository)
            }
        }
    }
}
