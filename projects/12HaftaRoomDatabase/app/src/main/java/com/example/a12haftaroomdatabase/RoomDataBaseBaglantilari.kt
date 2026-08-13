package com.example.a12haftaroomdatabase

import androidx.room.ColumnInfo
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.RoomDatabase

//Entities -->Class
@Entity("OgrenciBilgilerTablosu")
class ogrneciClass(
    @ColumnInfo("adi")
    var adi: String,
    @ColumnInfo("soyadi")
    var soyadi: String,
    @ColumnInfo("number")
    var number: Int,
    ){
    @PrimaryKey(autoGenerate = true)
    var id=0
}
//Dao-->Arayüz
@Dao
interface ogrenciDao{
    @Insert
    fun ekle(ogrenci: ogrneciClass)
    @Delete
    fun sil(ogrenci: ogrneciClass)
    @Query("SELECT * FROM OGRENCIBILGILERTABLOSU")
    fun hepsinigoster(): List<ogrneciClass>
}
//database tanımlanacak-->soyut sınıf olacak

abstract class ogrenciDatabase: RoomDatabase(){
    abstract  fun userdao():ogrenciDao
}