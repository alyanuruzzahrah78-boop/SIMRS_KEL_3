package com.example.simrskel3

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

// 1. ⚠️ PASTIKAN di bagian constructor ini memakai 'var', bukan 'val'
class LayananAdapter(private var listLayanan: List<Layanan.Layanan>) :
    RecyclerView.Adapter<LayananAdapter.LayananViewHolder>() {

    class LayananViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        // Inisialisasi komponen-komponen kalian seperti tvNamaLayanan, dll di sini
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LayananViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_layanan, parent, false)
        return LayananViewHolder(view)
    }

    override fun onBindViewHolder(holder: LayananViewHolder, position: Int) {
        val layanan = listLayanan[position]

        // ... (Kode kalian untuk nempelin data ke teks nama, harga, dll tetap di sini) ...

        // Kode menu titik tiga yang kita bahas sebelumnya
        holder.itemView.findViewById<ImageView>(R.id.btnMoreOptions).setOnClickListener { view ->
            val popup = androidx.appcompat.widget.PopupMenu(view.context, view)
            popup.menu.add(0, 1, 0, "Ubah Layanan")
            popup.menu.add(0, 2, 1, "Hapus Layanan")
            popup.setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    1 -> {
                        android.widget.Toast.makeText(view.context, "Mengubah: ${layanan.namaLayanan}", android.widget.Toast.LENGTH_SHORT).show()
                        true
                    }
                    2 -> {
                        android.widget.Toast.makeText(view.context, "Menghapus: ${layanan.namaLayanan}", android.widget.Toast.LENGTH_SHORT).show()
                        true
                    }
                    else -> false
                }
            }
            popup.show()
        }
    }

    override fun getItemCount(): Int {
        return listLayanan.size
    }

    // ==========================================
    // 🔥 TAMBAHKAN FUNGSI INI DI PALING BAWAH ADAPTER
    // ==========================================
    fun filterList(filteredList: List<Layanan.Layanan>) {
        this.listLayanan = filteredList
        notifyDataSetChanged() // Menyuruh RecyclerView menggambar ulang list sesuai hasil ketikan
    }
}