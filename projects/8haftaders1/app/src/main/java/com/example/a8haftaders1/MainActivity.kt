package com.example.a8haftaders1

import android.content.Intent
import android.content.res.Configuration
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        println("OncreatMetoduCalisiti")
        var button = findViewById<Button>(R.id.button)
        var isim = findViewById<EditText>(R.id.editTextText)

        button.setOnClickListener {
            val intent = Intent(this, MainActivity2::class.java)
            intent.putExtra("Gönderilen İsim", isim.text.toString())
            startActivity(intent)
        }

    }
    override fun onStart() {
        super.onStart()
        println("OnStartMedoduCalisti")
        var isim = findViewById<EditText>(R.id.editTextText)
        isim.text.clear()

    }
    override fun onResume() {
        super.onResume()
        println("OnResumeMetoduCalisti")
    }

    override fun onStop() {
        super.onStop()
        println("OnStopMeduduCalisti")
    }

    override fun onDestroy() {
        super.onDestroy()
        println("OnDestoryMeduduCalıstı")
    }
}