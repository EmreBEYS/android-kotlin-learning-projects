package com.example.hesapmakinesi1

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    // --- XML'deki Elemanlar için Değişkenler ---
    // XML'deki android:id="@+id/sonuc" ile eşleşecek
    private lateinit var sonuc: TextView
    // NOT: XML'inizde "islemText" (küçük işlem ekranı) olmadığı için
    // o değişken ve ilgili kodlar kaldırıldı.
    // --- Hesaplama Mantığı için Değişkenler ---
    private var operand1: Double? = null
    private var bekleyenIslem = ""
    private var yeniSayiGiriliyor = true
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // --- Değişkenleri XML'deki ID'ler ile eşleştirme ---
        try {
            // Kotlin kodunu XML'deki ID (R.id.sonuc) ile eşleştir
            sonuc = findViewById(R.id.sonuc)
        } catch (e: Exception) {
            Log.e("MainActivity", "XML ID 'sonuc' bulunamadı!", e)
        }

        // Başlangıçta ekranı sıfırla
        sifirlaEkran()
    }

    /**
     * XML'de android:onClick="sayisec" olan butonlar (0-9) bu fonksiyonu çağırır.
     * NOT: XML'inizde "." (nokta) butonu yok, bu yüzden
     * hesap makineniz şimdilik sadece tam sayılarla çalışacaktır.
     */
    fun sayisec(view: View) {
        val button = view as Button
        val tiklananSayi = button.text.toString()
        val mevcutMetin = sonuc.text.toString()

        if (yeniSayiGiriliyor) {
            sonuc.text = tiklananSayi
            yeniSayiGiriliyor = false
        } else {
            if (mevcutMetin == "0") {
                sonuc.text = tiklananSayi
            } else {
                sonuc.text = mevcutMetin + tiklananSayi
            }
        }
    }

    /**
     * XML'de android:onClick="islem" olan butonlar (+, -, *, /) bu fonksiyonu çağırır.
     */
    fun islem(view: View) {
        val button = view as Button
        val secilenIslem = button.text.toString()

        try {
            val ekrandakiSayi = sonuc.text.toString().toDouble()

            if (operand1 == null) {
                operand1 = ekrandakiSayi
            } else {
                val sonucHesapla = hesapla(operand1!!, ekrandakiSayi, bekleyenIslem)
                sonuc.text = sonucHesapla.toString()
                operand1 = sonucHesapla
            }

            bekleyenIslem = secilenIslem
            yeniSayiGiriliyor = true

            // XML'de "islemText" olmadığı için üstte işlemi gösteren satır kaldırıldı.

        } catch (e: NumberFormatException) {
            sonuc.text = "Hata"
        }
    }

    /**
     * XML'de android:onClick="esittir" olan buton (=) bu fonksiyonu çağırır.
     */
    fun esittir(view: View) {
        if (operand1 == null || bekleyenIslem == "") {
            return
        }

        try {
            val ikinciSayi = sonuc.text.toString().toDouble()
            val sonucHesapla = hesapla(operand1!!, ikinciSayi, bekleyenIslem)

            sonuc.text = sonucHesapla.toString()
            sifirlaEkran(sonucuGoster = false)

        } catch (e: NumberFormatException) {
            sonuc.text = "Hata"
        }
    }

    /**
     * Matematiksel hesaplamayı yapan yardımcı fonksiyon.
     */
    private fun hesapla(op1: Double, op2: Double, islem: String): Double {
        return when (islem) {
            "+" -> op1 + op2
            "-" -> op1 - op2
            "*" -> op1 * op2
            "/" -> {
                if (op2 == 0.0) Double.NaN // Hata
                else op1 / op2
            }
            else -> op1
        }
    }
    /**
     * EKRANI VE HAFIZAYI TEMİZLEME
     * XML'de android:onClick="ac" olarak ayarlandı.
     * Fonksiyon adını "kompleSifirla" yerine "ac" olarak değiştirdik.
     */
    fun ac(view: View) {
        sifirlaEkran()
    }
    /**
     * Hesap makinesini başlangıç durumuna getiren yardımcı fonksiyon.
     */
    private fun sifirlaEkran(sonucuGoster: Boolean = true) {
        operand1 = null
        bekleyenIslem = ""
        yeniSayiGiriliyor = true

        if (sonucuGoster) {
            sonuc.text = "0"
        }
    }
}