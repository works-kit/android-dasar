package com.multibahana.myapps.services

import com.multibahana.myapps.models.Product
import com.multibahana.myapps.models.Products
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface ProductService {

    @GET("products")
    suspend fun getProducts(
        @Query("limit") limit: Int? = null,
        @Query("skip") skip: Int? = null,
        @Query("select") select: String? = null,
        @Query("sortBy") sortBy: String? = null, // contoh: "title", "price"
        @Query("order") order: String? = null    // "asc" atau "desc"
    ): Response<Products>

    @GET("products/{id}")
    suspend fun getProductById(
        @Path("id") id: Int
    ): Response<Product>

    @GET("products/search")
    suspend fun searchProducts(
        @Query("q") query: String,
        @Query("limit") limit: Int? = null,
        @Query("skip") skip: Int? = null,
        @Query("select") select: String? = null,
        @Query("sortBy") sortBy: String? = null, // contoh: "title", "price"
        @Query("order") order: String? = null    // "asc" atau "desc"
    ): Response<Products>

    @POST("products/add")
    suspend fun addProduct(
        @Body product: Product
    ): Response<Product>

    // Update full data (PUT)
    @PUT("products/{id}")
    suspend fun updateProduct(
        @Path("id") id: Int,
        @Body product: Product
    ): Response<Product>

    // Update sebagian data (PATCH)
    @PATCH("products/{id}")
    suspend fun patchProduct(
        @Path("id") id: Int,
        @Body updates: Map<String, Any> // fleksibel untuk partial update
    ): Response<Product>

    @DELETE("products/{id}")
    suspend fun deleteProduct(
        @Path("id") id: Int
    ): Response<Product> // API DummyJson akan balikin data produk yg dihapus
}