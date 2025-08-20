package com.multibahana.myapps

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.lifecycle.lifecycleScope
import com.multibahana.myapps.activities.EditorActivity
import com.multibahana.myapps.activities.EditorActivity.Companion.dataStore
import com.multibahana.myapps.databinding.ActivityMainBinding
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

class DataStoreApp : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.datastore_main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.editButton.setOnClickListener {
            startActivity(Intent(this@DataStoreApp, EditorActivity::class.java))
        }
    }

    private fun initUI() {
        val fullNameKey = stringPreferencesKey("full_name")
        val ageKey = intPreferencesKey("age")

        runBlocking {
            val preferences = applicationContext.dataStore.data.first()
            val fullName = preferences[fullNameKey] ?: "-"
            val age = preferences[ageKey] ?: 0

            binding.fullName.text = fullName
            binding.age.text = age.toString()
        }
    }

    override fun onResume() {
        super.onResume()
        initUI()
    }
}