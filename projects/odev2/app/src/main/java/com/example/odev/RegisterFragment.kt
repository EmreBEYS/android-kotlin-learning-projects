package com.example.odev

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.viewpager2.widget.ViewPager2

class RegisterFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_register, container, false)
        val editName = view.findViewById<EditText>(R.id.editName)
        val editSurname = view.findViewById<EditText>(R.id.editSurname)
        val editUser = view.findViewById<EditText>(R.id.editUser)
        val editPass = view.findViewById<EditText>(R.id.editPass)
        val radioGroup = view.findViewById<RadioGroup>(R.id.colorGroup)
        val btnRegister = view.findViewById<Button>(R.id.btnRegister)
        btnRegister.setOnClickListener {
            val ad = editName.text.toString()
            val soyad = editSurname.text.toString()
            val kullanici = editUser.text.toString()
            val sifre = editPass.text.toString()
            if (ad.isEmpty() || soyad.isEmpty() || kullanici.isEmpty() || sifre.isEmpty()) {
                Toast.makeText(requireContext(), "Boş alan bırakmayın!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (radioGroup.checkedRadioButtonId == -1) {
                Toast.makeText(requireContext(), "Renk seçmelisiniz!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val renkId = radioGroup.checkedRadioButtonId
            val renk = view.findViewById<RadioButton>(renkId).text.toString()
            val sp = requireActivity().getSharedPreferences("bilgiler", Context.MODE_PRIVATE)
            sp.edit().apply {
                putString("kullanici", kullanici)
                putString("sifre", sifre)
                putString("renk", renk)
                apply()
            }
            val vp = requireActivity().findViewById<ViewPager2>(R.id.viewPager)
            vp.currentItem = 1 // Login fragmentına geç
            Toast.makeText(requireContext(), "Kayıt başarılı!", Toast.LENGTH_SHORT).show()
        }

        return view
    }
}