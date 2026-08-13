package com.example.labsinavtaslak

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.labsinavtaslak.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: OgrenciAdapter
    private lateinit var db: OgrenciDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Room DB
        db = OgrenciDatabase.getDatabase(this)

        // RecyclerView
        binding.recyclerView.layoutManager =
            LinearLayoutManager(this)

        listeyiYukle()
    }

    // Listeyi Room'dan çek
    private fun listeyiYukle() {
        val ogrenciList = db.ogrenciDao().hepsiniGetir()
        adapter = OgrenciAdapter(ogrenciList)
        binding.recyclerView.adapter = adapter
    }

    // AddItemActivity'den dönünce yenile
    override fun onResume() {
        super.onResume()
        listeyiYukle()
    }

    // Menu
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {

            R.id.menu_add -> {
                startActivity(Intent(this, AddItemActivity::class.java))
                true
            }

            R.id.menu_delete_all -> {
                db.ogrenciDao().tumunuSil()
                listeyiYukle()
                true
            }

            else -> super.onOptionsItemSelected(item)
        }
    }
}