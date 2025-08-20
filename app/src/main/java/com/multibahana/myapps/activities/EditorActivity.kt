package com.multibahana.myapps.activities

import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.multibahana.myapps.R
import com.multibahana.myapps.databinding.ActivityEditorBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class EditorActivity : AppCompatActivity() {
    private lateinit var binding: ActivityEditorBinding

    companion object {
        val Context.dataStore by preferencesDataStore("myApp")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityEditorBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.editor_main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        val sharedPref = application.getSharedPreferences("myApp", MODE_PRIVATE)
//        val editor = sharedPref?.edit()

        binding.saveButton.setOnClickListener {
            val fullname = binding.fullName.text.toString().trim()
            val ageText = binding.age.text.toString().trim()

            if (fullname.isNotEmpty() && ageText.isNotEmpty()) {
                val age = ageText.toIntOrNull() ?: 0

                CoroutineScope(Dispatchers.IO).launch {
                    saveUserData(fullname, age)
                }


                finish()
            } else {
                Toast.makeText(this, "Silahkan isi data", Toast.LENGTH_LONG).show()
            }
        }
    }

    private suspend fun saveUserData(fullName: String, age: Int) {
        val fullNameKey = stringPreferencesKey("full_name")
        val ageKey = intPreferencesKey("age")

        applicationContext.dataStore.edit { preferences ->
            preferences[fullNameKey] = fullName
            preferences[ageKey] = age
        }
    }
}