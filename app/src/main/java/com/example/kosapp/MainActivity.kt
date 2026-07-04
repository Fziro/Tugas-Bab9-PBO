package com.example.kosapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Hubungkan variabel Kotlin dengan komponen ID Button di XML
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        // 2. Berikan fungsi aksi ketika tombol "Masuk" diketuk pengguna
        btnLogin.setOnClickListener {
            // Membuat perintah perpindahan dari MainActivity ke HomeActivity
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)

            // Menutup halaman login agar saat user menekan tombol 'Back' di HP,
            // sistem tidak kembali ke halaman login lagi
            finish()
        }
    }
}