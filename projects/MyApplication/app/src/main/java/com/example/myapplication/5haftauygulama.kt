package com.example.myapplication

fun main() {
    print("Yaşınızı giriniz: ")
    val yas = readLine()!!.toInt()
    if (yas < 18) {
        println("Çocuksun")
    } else if (yas in 18..30) {
        println("Gençsiniz.")
    } else if (yas in 31..55) {
        println("Orta yaşlısınız.")
    } else {
        println("Yaşlısınız.")
    }
    when {
        yas < 18 -> println("Çocuksun")
        yas in 18..30 -> println("Gençsiniz.")
        yas in 31..55 -> println("Orta yaşlısınız.")
        else -> println("Yaşlısınız.")
    }
}