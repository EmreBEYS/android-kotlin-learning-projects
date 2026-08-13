package com.example.labsinavtaslak

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.labsinavtaslak.databinding.ActivityDetailBinding

class   DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Intent ile gelen veriler
        binding.tvAd.text = intent.getStringExtra("ad")
        binding.tvSoyad.text = intent.getStringExtra("soyad")
        binding.tvNumara.text = intent.getIntExtra("numara", 0).toString()
    }
}