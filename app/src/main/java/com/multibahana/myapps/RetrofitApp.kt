package com.multibahana.myapps

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.liveData
import com.multibahana.myapps.configs.RetrofitInstance
import com.multibahana.myapps.databinding.ActivityRetrofitAppBinding
import com.multibahana.myapps.services.AlbumService
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class RetrofitApp : AppCompatActivity() {
    private lateinit var binding : ActivityRetrofitAppBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityRetrofitAppBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val retrofitService = RetrofitInstance.getRetrofitInstance().create(AlbumService::class.java)

        CoroutineScope(Dispatchers.IO).launch {
            val response = retrofitService.getAlbums()
            if (response.isSuccessful) {
                val albumList = response.body()   // Ambil isi response

                withContext(Dispatchers.Main) {
                    albumList?.let { list ->
                        if (list.isNotEmpty()) {
                            // contoh: ambil album pertama
                            val albumTitle = "Album title: ${list[0].title}"
                            binding.titleTextView.text = albumTitle
                        }
                    }
                }
            } else {
                withContext(Dispatchers.Main) {
                    binding.titleTextView.text = "Error: ${response.code()}"
                }
            }
        }
//        val responseLiveData = liveData {
//            val response = retrofitService.getAlbums()
//            emit(response)
//        }
//
//        responseLiveData.observe(this) {
//            val albumList = it.body()?.listIterator()
//
//            if (albumList != null){
//                while (albumList.hasNext()){
//                    val albumItem = albumList.next()
//
//                    val albumTitle = "Album title ${albumItem.title}\n"
//                    binding.titleTextView.setText(albumTitle)
//                }
//            }
//        }
    }
}