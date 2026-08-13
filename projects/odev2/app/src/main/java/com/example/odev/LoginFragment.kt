package com.example.odev

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*

class LoginFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_login, container, false)
        val editUser = view.findViewById<EditText>(R.id.loginUser)
        val editPass = view.findViewById<EditText>(R.id.loginPass)
        val btnLogin = view.findViewById<Button>(R.id.btnLogin)
        btnLogin.setOnClickListener {
            val sp = requireActivity().getSharedPreferences("bilgiler", Context.MODE_PRIVATE)
            val kayitUser = sp.getString("kullanici", "")
            val kayitPass = sp.getString("sifre", "")
            if (editUser.text.toString() == kayitUser &&
                editPass.text.toString() == kayitPass) {
                startActivity(Intent(requireContext(), HomeActivity::class.java))
            } else {
                Toast.makeText(requireContext(), "Hatalı giriş!", Toast.LENGTH_SHORT).show()
            }
        }
        return view
    }
}