package com.example.labsinavtaslak

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.labsinavtaslak.databinding.RowItemBinding

class OgrenciAdapter(
    private val ogrenciList: List<OgrenciEntity>
) : RecyclerView.Adapter<OgrenciAdapter.OgrenciViewHolder>() {

    inner class OgrenciViewHolder(val binding: RowItemBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OgrenciViewHolder {
        val binding = RowItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return OgrenciViewHolder(binding)
    }

    override fun onBindViewHolder(holder: OgrenciViewHolder, position: Int) {
        val ogrenci = ogrenciList[position]

        // RecyclerView satırında ne göstereceğiz
        holder.binding.tvAd.text =
            "${ogrenci.adi} ${ogrenci.soyadi}"

        // ITEM CLICK → DETAIL
        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, DetailActivity::class.java)

            intent.putExtra("ad", ogrenci.adi)
            intent.putExtra("soyad", ogrenci.soyadi)
            intent.putExtra("numara", ogrenci.numara)

            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = ogrenciList.size
}