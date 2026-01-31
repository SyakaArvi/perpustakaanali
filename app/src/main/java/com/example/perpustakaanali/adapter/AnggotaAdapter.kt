package com.example.perpustakaanali.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.perpustakaanali.R
import com.example.perpustakaanali.model.Anggota

class AnggotaAdapter : ListAdapter<Anggota, AnggotaAdapter.AnggotaViewHolder>(AnggotaDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AnggotaViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_anggota, parent, false)
        return AnggotaViewHolder(view)
    }

    override fun onBindViewHolder(holder: AnggotaViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class AnggotaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvNama: TextView = itemView.findViewById(R.id.tvNamaAnggota)
        private val tvNim: TextView = itemView.findViewById(R.id.tvNimAnggota)

        fun bind(anggota: Anggota) {
            tvNama.text = anggota.nama
            tvNim.text = anggota.nim
        }
    }

    class AnggotaDiffCallback : DiffUtil.ItemCallback<Anggota>() {
        override fun areItemsTheSame(oldItem: Anggota, newItem: Anggota): Boolean = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Anggota, newItem: Anggota): Boolean = oldItem == newItem
    }
}