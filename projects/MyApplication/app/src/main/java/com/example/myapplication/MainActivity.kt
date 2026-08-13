package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        println("Merhaba Dunya")
        println(15+2)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApplicationTheme {
        Greeting("Android")
    }
}
fun hello(){
    println("Hello Malatya")
}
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