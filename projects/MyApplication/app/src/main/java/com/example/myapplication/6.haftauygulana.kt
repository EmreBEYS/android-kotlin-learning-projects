package com.example.myapplication

fun main() {
    print("Bir pozitif tam sayı giriniz: ")
    val n = readLine()?.toIntOrNull()
    if (n == null || n <= 0) {
        println("Geçersiz giriş! Pozitif bir tam sayı giriniz.")
        return
    }
    var i = 1
    var toplam = 0
    do {
        toplam += i
        i++
    } while (i <= n)
    val ortalama = toplam.toDouble() / n
    println("1'den $n'e kadar olan sayıların toplamı: $toplam")
    println("Ortalaması: $ortalama")
}