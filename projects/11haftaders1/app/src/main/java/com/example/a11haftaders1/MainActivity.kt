package com.example.a11haftaders1
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.a11haftaders1.databinding.ActivityMainBinding
class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.button.setOnClickListener {
            try {
                val db = this.openOrCreateDatabase("veritabani", MODE_PRIVATE, null)
                db.execSQL("CREATE TABLE IF NOT EXISTS ogrencibilgileri (name VARCHAR, surname VARCHAR, number INTEGER)")
                val name = binding.editTextText.text.toString()
                val surname = binding.editTextText2.text.toString()
                val number = binding.editTextText3.text.toString().toIntOrNull()
                db.execSQL("INSERT INTO ogrencibilgileri (name, surname, number) VALUES ('$name', '$surname', $number)")
                println("Kayıt Eklendi")
                var cursor=db.rawQuery("Select * from ogrencibilgileri",null)
                var cursorname=cursor.getColumnIndex("name")
                var cursorsurname=cursor.getColumnIndex("surname")
                var cursornumber=cursor.getColumnIndex("number")
                while (cursor.moveToNext()){
                    cursor.getString(cursorname)
                    cursor.getString(cursorsurname)
                    cursor.getInt(cursornumber)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}