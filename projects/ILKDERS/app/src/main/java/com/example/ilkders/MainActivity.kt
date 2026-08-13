package com.example.ilkders

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.annotation.NonNull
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
        // Kodlar buraya yazılır.
        var vizeEditText=findViewById<EditText>(R.id.editTextVize)
        var finalEditTest=findViewById<EditText>(R.id.editTextFinal)
        var hesaplaButton=findViewById<Button>(R.id.buttonHesapla)
        var sonuc=findViewById<TextView>(R.id.textViewSonuc)
        hesaplaButton.setOnClickListener {
            var vizeNotu=vizeEditText.text.toString().toIntOrNull()
            var finalNotu=finalEditTest.text.toString().toIntOrNull()
            if (vizeNotu!=null && finalNotu!=null){
                var ortalama=vizeNotu*0.4+finalNotu*0.6
                sonuc.text=ortalama.toString()
            }
            else{
                sonuc.text="Hesaplanamadı"
                }

        }
    }
}