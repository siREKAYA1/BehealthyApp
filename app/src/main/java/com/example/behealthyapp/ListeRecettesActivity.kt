package com.example.behealthyapp

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import org.json.JSONObject

class ListeRecettesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_liste_recettes)

        val listView = findViewById<ListView>(R.id.listViewRecettes)
        val recettesData = lireRecettesDepuisJSON()

        val nomsRecettes = recettesData.map { it["nom"] ?: "" }

        val adapter = ArrayAdapter<String>(
            this,
            android.R.layout.simple_list_item_1,
            nomsRecettes
        )
        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->
            val recetteSelectionnee = recettesData[position]
            val nom = recetteSelectionnee["nom"] ?: ""
            val ingredients = recetteSelectionnee["ingredients"] ?: ""

            Toast.makeText(this, "Ajout de : $nom", Toast.LENGTH_SHORT).show()

            val dbHelper = DBHelper(this)
            dbHelper.ajouterRecette(nom, ingredients)
        }
    }

    private fun lireRecettesDepuisJSON(): ArrayList<Map<String, String>> {
        val liste = ArrayList<Map<String, String>>()
        try {
            val inputStream = assets.open("recettes.json")
            val jsonString = inputStream.bufferedReader().use { it.readText() }
            val jsonObject = JSONObject(jsonString)
            val jsonArray = jsonObject.getJSONArray("recettes")

            for (i in 0 until jsonArray.length()) {
                val item = jsonArray.getJSONObject(i)
                val map = mapOf(
                    "nom" to item.getString("nom"),
                    "ingredients" to item.getString("ingredients")
                )
                liste.add(map)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return liste
    }
}