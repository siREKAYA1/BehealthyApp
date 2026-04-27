package com.example.behealthyapp

import android.content.Context
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView

class ProductAdapter(context: Context, private val products: Array<String>) :
    ArrayAdapter<String>(context, R.layout.list_item_product, products) {

    // Couleurs vives pour chaque produit
    private val colors = listOf(
        Color.rgb(33, 150, 243),   // Bleu
        Color.rgb(76, 175, 80),    // Vert
        Color.rgb(255, 87, 34),    // Orange
        Color.rgb(156, 39, 176),   // Violet
        Color.rgb(255, 193, 7),    // Jaune
        Color.rgb(233, 30, 99),    // Rose
        Color.rgb(0, 150, 136),    // Turquoise
        Color.rgb(121, 85, 72),    // Marron
        Color.rgb(63, 81, 181),    // Bleu indigo
        Color.rgb(255, 152, 0),    // Orange foncé
        Color.rgb(139, 195, 74),   // Vert clair
        Color.rgb(244, 67, 54)     // Rouge
    )

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.list_item_product, parent, false)

        val productName = view.findViewById<TextView>(R.id.productName)
        val product = products[position]
        productName.text = product

        // Appliquer une couleur différente pour chaque produit
        val backgroundColor = colors[position % colors.size]
        view.setBackgroundColor(backgroundColor)

        // Texte en blanc (plus lisible sur couleurs vives)
        productName.setTextColor(Color.WHITE)

        return view
    }
}