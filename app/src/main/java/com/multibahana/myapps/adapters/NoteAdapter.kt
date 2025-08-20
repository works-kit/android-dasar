package com.multibahana.myapps.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.multibahana.myapps.databinding.AdapterRoomcrudBinding
import com.multibahana.myapps.models.Note

class NoteAdapter(
    private var notes: ArrayList<Note>,
    private val listener: OnAdapterListener
) : RecyclerView.Adapter<NoteAdapter.NoteViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
        val binding = AdapterRoomcrudBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return NoteViewHolder(binding)
    }

    override fun getItemCount() = notes.size

    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {
        val note = notes[position]
        holder.bind(note, listener)
    }

    class NoteViewHolder(private val binding: AdapterRoomcrudBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(note: Note, listener: OnAdapterListener) {
            binding.textTitle.text = note.title
            binding.textTitle.setOnClickListener { listener.onClick(note) }
            binding.iconEdit.setOnClickListener { listener.onUpdate(note) }
            binding.iconDelete.setOnClickListener { listener.onDelete(note) }
        }
    }

    fun setData(newList: List<Note>) {
        notes.clear()
        notes.addAll(newList)
        notifyDataSetChanged() // 👈 kasih tahu RecyclerView
    }

    interface OnAdapterListener {
        fun onClick(note: Note)
        fun onUpdate(note: Note)
        fun onDelete(note: Note)
    }
}
