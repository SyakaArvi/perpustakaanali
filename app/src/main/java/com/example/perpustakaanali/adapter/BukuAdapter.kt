package com.example.perpustakaanali.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.perpustakaanali.R // Pastikan import ini benar
import com.example.perpustakaanali.model.Buku

class BukuAdapter : ListAdapter<Buku, BukuAdapter.BukuViewHolder>(BukuDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BukuViewHolder {
        // Pastikan R.layout.item_buku sesuai dengan nama file XML di atas
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_buku, parent, false)
        return BukuViewHolder(view)
    }

    override fun onBindViewHolder(holder: BukuViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class BukuViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        // Hubungkan variabel dengan ID yang ada di item_buku.xml
        private val tvJudul: TextView = itemView.findViewById(R.id.tvJudulBuku)
        private val tvPenulis: TextView = itemView.findViewById(R.id.tvPenulisBuku)

        fun bind(buku: Buku) {
            tvJudul.text = buku.judul
            tvPenulis.text = buku.penulis
        }
    }

    class BukuDiffCallback : DiffUtil.ItemCallback<Buku>() {
        override fun areItemsTheSame(oldItem: Buku, newItem: Buku): Boolean = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Buku, newItem: Buku): Boolean = oldItem == newItem
    }
}