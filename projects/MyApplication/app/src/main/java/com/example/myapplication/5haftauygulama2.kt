package com.example.myapplication

fun main(){
    var dizi=arrayOf(2,6,8,10)
    println(dizi[0]*10)
    println(dizi[1]*10)
    println(dizi[2]*10)
    println(dizi[3]*10)
    // Dongular
    for (i in dizi){
        println(i*10)
    }
    var dizi2=arrayOf(2,34,6,7,8,9,123)
    for (i in dizi2)
        print("Carpim sonucu: "+(i*2))

    var dizi3=arrayOf("Pazartesi","Sali","Carsamba","Persembe","Cuma","Cumartesi","Pazar")
    for (i in dizi3){
        println(i)}
    for (i in 0..6)
        println("Degiskenin deger: "+i)
    for (i in 0..7)
        println("Merhaba")
    for (i in 0..12 step 2)
        println("Sayilar: "+i)
    for (i in 10 downTo 0)
        println("Sayilar: "+i)
}