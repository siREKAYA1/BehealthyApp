package com.example.behealthyapp

import android.os.Bundle
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class CatalogueActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_catalogue)

        val listView = findViewById<ListView>(R.id.listViewSportsProducts)

        // Charger le tableau de produits sportifs
        val products = resources.getStringArray(R.array.sports_products)

        // Utiliser l'adaptateur personnalisé avec couleurs
        val adapter = ProductAdapter(this, products)
        listView.adapter = adapter

        // Gérer le clic sur un produit
        listView.setOnItemClickListener { parent, _, position, _ ->
            val product = parent.getItemAtPosition(position).toString()
            Toast.makeText(this, "Produit sélectionné : $product", Toast.LENGTH_SHORT).show()
        }
    }
}