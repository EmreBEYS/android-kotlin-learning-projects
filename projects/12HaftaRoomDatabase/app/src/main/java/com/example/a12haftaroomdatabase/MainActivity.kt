package com.example.a12haftaroomdatabase

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.room.Room
import androidx.room.RoomDatabase

class MainActivity : AppCompatActivity() {
    private lateinit var db:ogrenciDatabase
    private lateinit var dao: ogrenciDao
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        db = Room.databaseBuilder(this, ogrenciDatabase::class.java, "Veri_tabani").allowMainThreadQueries().build()
        var ogrenci1= ogrneciClass("Ahmet","Demir",18)
        dao.ekle(ogrenci1)
        var liste=dao.hepsinigoster()
        for(o1 in liste){
            println("Ogrneci Adi: "+o1.adi)
        }

    }
}