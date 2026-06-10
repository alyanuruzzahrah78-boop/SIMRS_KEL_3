package com.example.simrskel3

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class KelolaLayananActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_kelola_layanan) // Menghubungkan ke layout Activity

        // 1. Siapkan Data Dummy murni
        val dataLayanan = listOf(
            Layanan.Layanan(1, "Konsultasi Umum", "Poli Umum • Reguler", 150000, "Aktif"),
            Layanan.Layanan(2, "Vaksinasi Influenza", "Poli Imunisasi • Paket", 450000, "Aktif"),
            Layanan.Layanan(3, "Rontgen Dada (Thorax)", "Radiologi • Penunjang", 280000, "Aktif"),
            Layanan.Layanan(4, "Cek Gula Darah", "Laboratorium • Rutin", 75000, "Aktif")
        )

        // 2. Inisialisasi RecyclerView (Pastikan ID 'rvLayanan' ini ada di activity_kelola_layanan.xml)
        val rvLayanan = findViewById<RecyclerView>(R.id.rvLayanan)

        // 3. Pasang LayoutManager dan Adapter yang sudah bebas eror kemarin
        rvLayanan.layoutManager = LinearLayoutManager(this)
        rvLayanan.adapter = LayananAdapter(dataLayanan)

        val fabTambah = findViewById<com.google.android.material.floatingactionbutton.FloatingActionButton>(R.id.fabTambahLayanan)

        fabTambah.setOnClickListener {
            // 🛠️ Logika ketika tombol (+) diklik
            // Misal besok kalau sudah bikin halaman tambah data, tinggal pakai intent:
            // val intent = Intent(this, TambahLayananActivity::class.java)
            // startActivity(intent)

            // Sementara kasih pesan pop-up dulu buat ngetes tombolnya aktif atau belum
            android.widget.Toast.makeText(this, "Tombol Tambah Layanan Diklik!", android.widget.Toast.LENGTH_SHORT).show()
        }
    }
}