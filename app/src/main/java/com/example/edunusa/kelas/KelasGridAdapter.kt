package com.example.edunusa.kelas

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.edunusa.DetailMateriActivity
import com.example.edunusa.R
import com.example.edunusa.databinding.ItemKelasGridBinding

class KelasGridAdapter(
    private val context: Context,
    private val kelasList: List<KelasProductModel>
) : RecyclerView.Adapter<KelasGridAdapter.KelasViewHolder>() {

    inner class KelasViewHolder(val binding: ItemKelasGridBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): KelasViewHolder {
        val binding = ItemKelasGridBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return KelasViewHolder(binding)
    }

    override fun onBindViewHolder(holder: KelasViewHolder, position: Int) {
        val item = kelasList[position]
        holder.binding.tvCategory.text = item.category
        holder.binding.tvName.text = item.name
        holder.binding.tvModuleInfo.text = item.moduleInfo

        if (item.imageUrl.isNotEmpty()) {
            Glide.with(context)
                .load(item.imageUrl)
                .placeholder(R.drawable.logo_edunusa)
                .error(R.drawable.logo_edunusa)
                .into(holder.binding.imgKelas)
        } else {
            holder.binding.imgKelas.setImageResource(R.drawable.logo_edunusa)
        }

        holder.itemView.setOnClickListener {
            val intent = Intent(context, DetailMateriActivity::class.java).apply {
                putExtra("EXTRA_SUBJECT", item.category)
                putExtra("EXTRA_MODUL", item.moduleInfo)
                putExtra("EXTRA_TITLE", item.name)
                putExtra("EXTRA_DESC", "Pelajari materi lengkap ${item.name} bersama tentor EduNusa.")
                putExtra("EXTRA_DURATION", "⏱ 45 Menit")
                putExtra("EXTRA_LEVEL", "SMP Kelas 7")
                putExtra("EXTRA_RATING", 4.9)
                putExtra("EXTRA_IMAGE_URL", item.imageUrl)
            }
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = kelasList.size
}
