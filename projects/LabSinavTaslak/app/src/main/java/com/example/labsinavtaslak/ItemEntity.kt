package com.example.labsinavtaslak
import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "ogrenci_bilgiler")
data class OgrenciEntity(

    @ColumnInfo(name = "adi")
    val adi: String,

    @ColumnInfo(name = "soyadi")
    val soyadi: String,

    @ColumnInfo(name = "numara")
    val numara: Int
) {
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0
}