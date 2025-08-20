package com.multibahana.myapps.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.multibahana.myapps.models.Product
import com.multibahana.myapps.repositories.ProductRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {
    private val repository = ProductRepository()

    private val _products = MutableLiveData<List<Product>>()
    val products: LiveData<List<Product>> = _products

    private val _product = MutableLiveData<Product>()
    val product: LiveData<Product> = _product

    private val _newProduct = MutableLiveData<Product>()
    val newProduct: LiveData<Product> = _newProduct

    private val _updatedProduct = MutableLiveData<Product>()
    val updatedProduct: LiveData<Product> = _updatedProduct

    private val _deletedProduct = MutableLiveData<Product>()
    val deletedProduct: LiveData<Product> = _deletedProduct

    fun fetchProducts(
        limit: Int? = null,
        skip: Int? = null,
        select: String? = null,
        sortBy: String? = null,
        order: String? = null
    ) {
        viewModelScope.launch {
            val response = repository.getProducts(limit, skip, select, sortBy, order)
            if (response.isSuccessful) {
                _products.value = response.body()?.products ?: emptyList()
            }
        }
    }

    fun searchProducts(
        query: String,
        limit: Int? = null,
        skip: Int? = null,
        select: String? = null,
        sortBy: String? = null,
        order: String? = null
    ) {
        viewModelScope.launch {
            val response = repository.searchProducts(query, limit, skip, select, sortBy, order)
            if (response.isSuccessful) {
                _products.value = response.body()?.products ?: emptyList()
            }
        }
    }

    fun fetchProductById(id: Int) {
        viewModelScope.launch {
            val response = repository.getProductById(id)
            if (response.isSuccessful) {
                _product.postValue(response.body())
            }
        }
    }

    fun addProduct(product: Product) {
        viewModelScope.launch {
            val response = repository.addProduct(product)
            if (response.isSuccessful) {
                _newProduct.value = response.body()
            }
        }
    }

    fun updateProduct(id: Int, product: Product) {
        viewModelScope.launch {
            val response = repository.updateProduct(id, product)
            if (response.isSuccessful) {
                _updatedProduct.value = response.body()
            }
        }
    }

    fun patchProduct(id: Int, updates: Map<String, Any>) {
        viewModelScope.launch {
            val response = repository.patchProduct(id, updates)
            if (response.isSuccessful) {
                _updatedProduct.value = response.body()
            }
        }
    }

    fun deleteProduct(id: Int) {
        viewModelScope.launch {
            val response = repository.deleteProduct(id)
            if (response.isSuccessful) {
                _deletedProduct.value = response.body()
            }
        }
    }
}