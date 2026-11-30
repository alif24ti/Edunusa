package com.example.edunusa.materi

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.edunusa.data.model.Materi
import com.example.edunusa.databinding.ItemMateriApiBinding

class MateriAdapter(
    private val onEdit: (Materi) -> Unit,
    private val onDelete: (Materi) -> Unit
) : RecyclerView.Adapter<MateriAdapter.MateriViewHolder>() {

    private val items = mutableListOf<Materi>()

    class MateriViewHolder(val binding: ItemMateriApiBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup, viewType: Int
    ): MateriViewHolder {
        val binding = ItemMateriApiBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return MateriViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MateriViewHolder, position: Int) {
        val materi = items[position]
        holder.binding.tvJudul.text = materi.judul
        holder.binding.tvDeskripsi.text = materi.pemateri
        holder.binding.btnEdit.setOnClickListener { onEdit(materi) }
        holder.binding.btnDelete.setOnClickListener { onDelete(materi) }
    }

    override fun getItemCount(): Int = items.size

    fun updateMateri(newMateri: List<Materi>) {
        items.clear()
        items.addAll(newMateri)
        notifyDataSetChanged()
    }
}
