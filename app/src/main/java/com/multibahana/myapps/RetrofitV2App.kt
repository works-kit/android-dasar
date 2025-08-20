package com.multibahana.myapps

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.multibahana.myapps.adapters.ProductAdapter
import com.multibahana.myapps.databinding.ActivityRetrofitV2AppBinding
import com.multibahana.myapps.factories.AuthViewModelFactory
import com.multibahana.myapps.models.Product
import com.multibahana.myapps.viewmodels.AuthViewModel
import com.multibahana.myapps.viewmodels.ProductViewModel

class RetrofitV2App : AppCompatActivity() {
    private lateinit var binding: ActivityRetrofitV2AppBinding
    private val productViewModel: ProductViewModel by viewModels()
    val authViewModel: AuthViewModel by viewModels {
        AuthViewModelFactory(applicationContext)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityRetrofitV2AppBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(this)

        productViewModel.fetchProducts()
//        productViewModel.fetchProducts(limit = 10, skip = 0, select = "title,price")
//        productViewModel.fetchProducts(limit = 10, skip = 0, sortBy = "title", order = "desc")

        productViewModel.products.observe(this) { products ->
            binding.recyclerView.adapter = ProductAdapter(products) { product ->
                if (product.id != null) {
                    productViewModel.fetchProductById(product.id)
                    Toast.makeText(this, "${product.title} - $${product.price}", Toast.LENGTH_SHORT)
                        .show()
                }
            }
        }

        binding.searchButton.setOnClickListener {
            val query = binding.searchView.text.toString()
            if (query.isNotEmpty()) {
                productViewModel.searchProducts(
                    query,
                    limit = 5,
                    skip = 5,
                    select = "title,price",
                    sortBy = "title",
                    order = "asc"
                )
            } else {
                productViewModel.fetchProducts()
            }
        }

//        val newProduct = Product(
//            title = "BMW Pencil",
//            description = "Super cool pencil",
//            price = 100.00,
//            category = "stationery"
//        )
//
//        productViewModel.addProduct(newProduct)
//
//        productViewModel.newProduct.observe(this) { product ->
//            Toast.makeText(this, "Produk ditambahkan: ${product.title}", Toast.LENGTH_SHORT).show()
//        }

//        productViewModel.deleteProduct(1)
//
//        productViewModel.deletedProduct.observe(this) { product ->
//            Toast.makeText(this, "Produk terhapus: ${product.title}", Toast.LENGTH_SHORT).show()
//        }

//        val updatedProduct = Product(
//            title = "iPhone Galaxy +1",
//            description = "iPhone Galaxy +1",
//            price = 1200.00,
//        )
//
//        productViewModel.updateProduct(1, updatedProduct)

//        val updates = mapOf(
//            "title" to "iPhone Galaxy +1"
//        )
//
//        productViewModel.patchProduct(1, updates)

        authViewModel.login("emilys", "emilyspass")

        authViewModel.loginResult.observe(this) { result ->
            result.onSuccess {
                Toast.makeText(this, "Login sukses: ${it.username}", Toast.LENGTH_SHORT).show()
            }
            result.onFailure {
                Toast.makeText(this, "Error: ${it.message}", Toast.LENGTH_SHORT).show()
            }
        }

        // observe token
        authViewModel.refreshToken.observe(this) { token ->
            Log.i("REFRESH_TOKEN", token ?: "null")
        }

        authViewModel.accessToken.observe(this) { token ->
            Log.i("ACCESS_TOKEN", token ?: "null")
        }
    }
}