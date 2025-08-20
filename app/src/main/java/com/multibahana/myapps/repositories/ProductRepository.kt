package com.multibahana.myapps.repositories

import com.multibahana.myapps.configs.RetrofitInstance
import com.multibahana.myapps.configs.RetrofitV2Instance
import com.multibahana.myapps.models.Product
import com.multibahana.myapps.models.Products
import com.multibahana.myapps.services.ProductService
import retrofit2.Response

class ProductRepository {
    private val api = RetrofitV2Instance.createService(ProductService::class.java)

    suspend fun getProducts(
        limit: Int? = null,
        skip: Int? = null,
        select: String? = null,
        sortBy: String? = null,
        order: String? = null
    ) = api.getProducts(limit, skip, select, sortBy, order)

    suspend fun searchProducts(
        query: String,
        limit: Int? = null,
        skip: Int? = null,
        select: String? = null,
        sortBy: String? = null,
        order: String? = null
    ) = api.searchProducts(query, limit, skip, select, sortBy, order)

    suspend fun getProductById(id: Int): Response<Product> {
        return api.getProductById(id)
    }

    suspend fun addProduct(product: Product) = api.addProduct(product)

    suspend fun updateProduct(id: Int, product: Product) = api.updateProduct(id, product)

    suspend fun patchProduct(id: Int, updates: Map<String, Any>) = api.patchProduct(id, updates)

    suspend fun deleteProduct(id: Int) = api.deleteProduct(id)
}
