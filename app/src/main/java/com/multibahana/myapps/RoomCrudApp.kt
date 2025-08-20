package com.multibahana.myapps

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.multibahana.myapps.activities.EditRoomActivity
import com.multibahana.myapps.adapters.NoteAdapter
import com.multibahana.myapps.databinding.ActivityRoomCrudAppBinding
import com.multibahana.myapps.configs.Constant
import com.multibahana.myapps.models.Note
import com.multibahana.myapps.configs.NoteDB
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class RoomCrudApp : AppCompatActivity() {
    private lateinit var binding: ActivityRoomCrudAppBinding

    val db by lazy { NoteDB(this) }

    private lateinit var noteAdapter: NoteAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityRoomCrudAppBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.roomcrud_main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        onSetupListener()
        onSetupRecyclerView()
    }


    override fun onResume() {
        super.onResume()
        loadNotes()
    }

    private fun intentEdit(noteId: Int, intentType: Int) {
        startActivity(
            Intent(this@RoomCrudApp, EditRoomActivity::class.java)
                .putExtra("noteId", noteId)
                .putExtra("intentType", intentType)
        )

    }

    private fun onSetupRecyclerView() {
        noteAdapter = NoteAdapter(arrayListOf(), object : NoteAdapter.OnAdapterListener {
            override fun onClick(note: Note) {
                intentEdit(note.id, Constant.TYPE_READ)
            }

            override fun onUpdate(note: Note) {
                intentEdit(note.id, Constant.TYPE_UPDATE)
            }

            override fun onDelete(note: Note) {
                AlertDialog.Builder(this@RoomCrudApp)
                    .setTitle("Hapus Catatan")
                    .setMessage("${note.title}")
                    .setPositiveButton("Hapus") { _, _ ->
                        CoroutineScope(Dispatchers.IO).launch {
                            db.noteDao().deleteNote(note)
                            loadNotes()
                        }
                    }
                    .setNegativeButton("Batal", null)
                    .show()
            }

        })

        binding.listNote.apply {
            layoutManager = LinearLayoutManager(this@RoomCrudApp)
            adapter = noteAdapter
        }
    }

    private fun onSetupListener() {
        binding.buttonCreate.setOnClickListener {
            intentEdit(0, Constant.TYPE_CREATE)
        }
    }

    private fun loadNotes() {
        CoroutineScope(Dispatchers.IO).launch {
            val notes = db.noteDao().getNotes()
            withContext(Dispatchers.Main) {
                noteAdapter.setData(notes)
            }
        }
    }
}