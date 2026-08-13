package com.example.myapplication

fun main(){
    // Diziler
    var dizi= arrayOf(2,3,4,"15")
    println(dizi) //Adresini yazdırır
    println(dizi.joinToString())
    dizi=dizi+99 //diziye elaman eklerken kulanır.Son kısmına ekleniir
    println(dizi.joinToString())
    dizi.set(0,4) //dizi.set(index adresi,sayi) şekilinde indexteyi sayının değerini değişterebilirsin
    println(dizi.joinToString())//Noktalı ifadeleri kabul etmez integer değer integer değerle değişir.
    dizi[3]=52
    println(dizi.joinToString())
    val dizininelamansayisi=dizi.size
    println("Dizinin elaman sayisi: $dizininelamansayisi")

    /*Kulanıcıdan veri alma
    print("Lutfen bir yazi yazınız")
    var input1=readLine() // Kulanıcıdan input olmak için readLine() konudu kulanılır.
    println("Girilen kelime: $input1")

    print("Lutfen bir sayi giriniz: ")
    var input2=readLine()!!.toInt()
    println("Girilwn sayi: $input2")
    */
    //Listler ve Setler
    var liste1= ArrayList<Int>()//Any yazılıdğında string,char ve integer değerleride kulanılır. 
    liste1.add(3)
    liste1.add(4)
    liste1.add(34)
    liste1.set(0,0)
    val listeuzunluk=liste1.size
    println(liste1)
    println(listeuzunluk)
}