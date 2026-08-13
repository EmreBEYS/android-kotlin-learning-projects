package com.example.myapplication

fun main(){
    //Listler
    var liste1=arrayOf(2,3,4,5,6,7)
    println(liste1.joinToString())
    println(liste1[1])


    // Setler
    var set1=setOf<Int>(1,2,3,4,5,6,7,8)
    println("Yazdiginiz set: $set1")
    println(set1.elementAt(1)) //Kotlinde setlerde indexteki sayıları vermesi için set.elementAt(index= )yazarak elde edilir.
    println("Setin eleman sayisi: "+set1.size)
    set1.forEach { println(it) }

     var set2=hashSetOf<String>()
    set2.add("Malatya")
    set2.add("Hatay")
    set2.add("Kahramanmaras")
    set2.add("Elazıg")
    println("Yazılan set: "+set2)


    //Listelerde İslemler
    var sehirler=arrayOf("Malatya","Kocaeli","Elazıg")
    var plakalar=arrayOf(44,41,23)
    println("Sehir: ${sehirler[0]} ve plakası:${plakalar[0]}")
    println("Sehir: ${sehirler[1]} ve plakası:${plakalar[1]}")
    println("Sehir: ${sehirler[2]} ve plakası:${plakalar[2]}")

    var sozluk=hashMapOf<String, Int>()
    sozluk.put("Malatya",44)
    sozluk.put("Kocaeli",41)
    sozluk.put("Ankara",6)
    println("Yeni sozluk= $sozluk")
    println("Sehrimiz: "+sozluk["Malatya"])

    var sozluk2=hashMapOf<String,Int>("Malatya" to 44,"Elazıg" to 23,"Adana" to 1 )
    println(sozluk2)

    var sayi1=11
    println(sayi1)
    sayi1=+sayi1
    println(sayi1)
    sayi1=sayi1++
    println(sayi1)
    sayi1=sayi1+1
    println(sayi1)

}