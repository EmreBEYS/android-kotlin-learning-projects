package com.example.myapplication

import androidx.collection.emptyLongSet

fun main(){
    val day1=3;
    if (day1==1)
        println("pazartesi")
    else if(day1==2)
        println("sali")
    else if(day1==3)
        println("carsamba")
    else
        println("diger gunler")
    when(day1){
        1->"pazartesi"
        2->"sali"
        3->"carsamba"
        else -> "diger gunler"
    }
}