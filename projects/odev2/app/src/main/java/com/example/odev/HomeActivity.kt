package com.example.odev

import android.content.Context
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.graphics.Color
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)
        val sp = getSharedPreferences("bilgiler", Context.MODE_PRIVATE)

        val kullanıcı = sp.getString("kullanici", "")
        val renk = sp.getString("renk", "Kırmızı")

        val layout = findViewById<ConstraintLayout>(R.id.homeLayout)
        val text = findViewById<TextView>(R.id.welcomeText)

        text.text = "Hoş Geldiniz $kullanıcı"

        when (renk) {
            "Kırmızı" -> layout.setBackgroundColor(Color.RED)
            "Mavi" -> layout.setBackgroundColor(Color.BLUE)
            "Yeşil" -> layout.setBackgroundColor(Color.GREEN)
            "Mor" -> layout.setBackgroundColor(Color.MAGENTA)
        }
    }
}