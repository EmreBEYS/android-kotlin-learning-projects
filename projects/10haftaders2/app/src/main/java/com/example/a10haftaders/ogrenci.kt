package com.example.a10haftaders

class ogrenci {
    var ogrencino=20
    var ogrenciname="Ahmet"
    var ogrencisoyadı="Demir"
}

class ogrenci2(var ogrencino: Int ,var  names: String ,var surname: String){
    fun ortalamahesapla( vize:Int,final:Int){
        var dersnotu=vize*0.4+final*0.6
        println(dersnotu)
    }
}

