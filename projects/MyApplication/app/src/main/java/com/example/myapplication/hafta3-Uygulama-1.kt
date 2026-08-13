package com.example.myapplication
fun main(){
    //Ikı sayının ortlamasını alan program
    print("Lutfen bir sayi giriniz: ")
    var sayi1=readLine()!!.toInt()
    println("Girilwn sayi: $sayi1")


    print("Lutfen bir sayi giriniz: ")
    var sayi2=readLine()!!.toInt()
    println("Girilwn sayi: $sayi2")

    var ortalama: Float=(sayi1+sayi2)/2f
    println("Girilen iki sayinin ortlalaması: $ortalama")
}