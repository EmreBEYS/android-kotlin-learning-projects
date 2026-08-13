package com.example.a8haftaders1

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        var button = findViewById<Button>(R.id.button2)
        var extras = intent.extras ?: return
        var gönderilenIsim = extras.getString("Gönderilen İsim", "İsim Yok")
        var textView = findViewById<TextView>(R.id.textView2)
        textView.text = "Hoşgeldiniz $gönderilenIsim"
        button.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.putExtra("Gönderilen İsim", gönderilenIsim)
            startActivity(intent)}
    }
}