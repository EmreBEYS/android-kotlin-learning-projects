package com.example.myapplication
fun main(){
    var sayi:Int?= null
    println(sayi)
    var sayi2:Int=245
    println(sayi2)
    // Null ihtimali olan degerlerle çarpma ve toplama alır. İki tane ünlem işaratiyle işlem yapar

    var sayi3:Int?=15
    println("Sayiniz: $sayi3")
    println(sayi3!!*7)
}