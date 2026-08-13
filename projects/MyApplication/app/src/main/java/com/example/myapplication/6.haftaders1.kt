package com.example.myapplication

fun main(){
    /*while (koşul){ True ise çalıştırır sonuza kadar çalışır bir sayaç oluşturak artırıp yada azaltılır
        Komut
    }
    */
    var sayac=0;
    while(sayac<20){
        println("Sayacin degeri: "+sayac);
        sayac++;
    }
    var i=0;
    while (i++<10){
        if(i==2){
            continue
        }
        println(i)
    }
    do {
        println("Sayacın son degeri: "+sayac)
        sayac++
    }while (sayac<20)
    //Kulancıdan alınan sayıya kadar o sayıları topla
}