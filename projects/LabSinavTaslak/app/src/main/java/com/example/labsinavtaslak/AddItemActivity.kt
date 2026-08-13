package com.example.labsinavtaslak

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.labsinavtaslak.databinding.ActivityAddItemBinding

class AddItemActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddItemBinding
    private lateinit var db: OgrenciDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityAddItemBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = OgrenciDatabase.getDatabase(this)

        binding.btnKaydet.setOnClickListener {

            val ad = binding.etAd.text.toString().trim()
            val soyad = binding.etSoyad.text.toString().trim()
            val numaraText = binding.etNumara.text.toString().trim()

            if (ad.isEmpty() || soyad.isEmpty() || numaraText.isEmpty()) {
                Toast.makeText(
                    this,
                    "Tüm alanları doldurun",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val numara = numaraText.toInt()

            // 🔥 ROOM INSERT
            db.ogrenciDao().ekle(
                OgrenciEntity(
                    adi = ad,
                    soyadi = soyad,
                    numara = numara
                )
            )

            Toast.makeText(
                this,
                "Kayıt eklendi",
                Toast.LENGTH_SHORT
            ).show()

            finish() //sistemin kayıtı ekleyip işlemi bitirdiğini bildirir.
        }
    }
}