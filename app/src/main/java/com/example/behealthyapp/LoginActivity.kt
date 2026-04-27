package com.example.behealthyapp

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var pref: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val etClientName = findViewById<EditText>(R.id.etClientName)
        val cbRemember = findViewById<CheckBox>(R.id.cbRemember)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        pref = getSharedPreferences("RecettesPrefs", Context.MODE_PRIVATE)

        // Charger les préférences sauvegardées
        val savedName = pref.getString("CLIENT", "")
        val isChecked = pref.getBoolean("REMEMBER", false)

        if (!savedName.isNullOrEmpty()) {
            etClientName.setText(savedName)
        }
        cbRemember.isChecked = isChecked

        btnLogin.setOnClickListener {
            val clientName = etClientName.text.toString()

            if (clientName.isEmpty()) {
                Toast.makeText(this, "Veuillez entrer votre nom", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val editor = pref.edit()
            if (cbRemember.isChecked) {
                editor.putString("CLIENT", clientName)
                editor.putBoolean("REMEMBER", true)
            } else {
                editor.remove("CLIENT")
                editor.putBoolean("REMEMBER", false)
            }
            editor.apply()

            Toast.makeText(this, "Bienvenue $clientName !", Toast.LENGTH_SHORT).show()

            // Navigate to ListeRecettesActivity (Original destination)
            val intent = Intent(this, ListeRecettesActivity::class.java)
            startActivity(intent)
        }
    }
}