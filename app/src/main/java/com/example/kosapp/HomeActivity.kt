package com.example.kosapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Menghidupkan wajah halaman dashboard
        setContentView(R.layout.activity_home)
    }
}