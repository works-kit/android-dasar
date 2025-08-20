package com.multibahana.myapps.activities

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.multibahana.myapps.R
import com.multibahana.myapps.databinding.ActivityEditRoomBinding
import com.multibahana.myapps.configs.Constant
import com.multibahana.myapps.models.Note
import com.multibahana.myapps.configs.NoteDB
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class EditRoomActivity : AppCompatActivity() {
    private lateinit var binding: ActivityEditRoomBinding

    val db by lazy { NoteDB(this) }

    private var noteId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityEditRoomBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        onSetuptView()
        onSetupListener()
    }

    private fun onSetuptView() {
        val intentType = intent.getIntExtra("intentType", 0)

        when (intentType) {
            Constant.TYPE_READ -> {
                binding.buttonSave.visibility = View.GONE
                binding.buttonUpdate.visibility = View.GONE
                getNote()
            }

            Constant.TYPE_CREATE -> {
                binding.buttonSave.visibility = View.VISIBLE
                binding.buttonUpdate.visibility = View.GONE
            }

            Constant.TYPE_UPDATE -> {
                binding.buttonSave.visibility = View.GONE
                binding.buttonUpdate.visibility = View.VISIBLE
                getNote()
            }
        }
    }

    private fun getNote() {
         noteId = intent.getIntExtra("noteId", 0)

        CoroutineScope(Dispatchers.IO).launch {
            val note = db.noteDao().getNote(noteId)
            binding.editTitle.setText(note.title)
            binding.editNote.setText(note.note)
        }
    }

    private fun onSetupListener() {
        binding.buttonSave.setOnClickListener {
            CoroutineScope(Dispatchers.IO).launch {
                db.noteDao().addNote(
                    Note(
                        0,
                        binding.editTitle.text.toString(),
                        binding.editNote.text.toString()
                    )
                )
                finish()
            }
        }

        binding.buttonUpdate.setOnClickListener {
            CoroutineScope(Dispatchers.IO).launch {
                db.noteDao().updateNote(
                    Note(
                        noteId,
                        binding.editTitle.text.toString(),
                        binding.editNote.text.toString()
                    )
                )
                finish()
            }
        }
    }
}