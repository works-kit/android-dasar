package com.multibahana.myapps.models

data class Product(
    val id: Int? = null,
    val title: String,
    val description: String,
    val price: Double,
    var category: String? = null,
    var discountPercentage: Double? = null,
    var stock: Int? = null,
    var brand: String? = null,
    var thumbnail: String? = null
)

