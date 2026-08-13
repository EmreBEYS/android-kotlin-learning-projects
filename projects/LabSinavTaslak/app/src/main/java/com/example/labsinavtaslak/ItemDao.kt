package com.example.labsinavtaslak

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

@Dao
interface OgrenciDao {

    @Insert
    fun ekle(ogrenci: OgrenciEntity)

    @Query("DELETE FROM ogrenci_bilgiler")
    fun tumunuSil()


    @Query("SELECT * FROM ogrenci_bilgiler")
    fun hepsiniGetir(): List<OgrenciEntity>

}