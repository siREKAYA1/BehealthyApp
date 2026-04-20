package com.example.behealthyapp

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DBHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "recettes.db"
        private const val DATABASE_VERSION = 1
        private const val TABLE_NAME = "recettes"
        private const val COLUMN_ID = "id"
        private const val COLUMN_NOM = "nom"
        private const val COLUMN_INGREDIENTS = "ingredients"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createTable = """
            CREATE TABLE $TABLE_NAME (
                $COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COLUMN_NOM TEXT NOT NULL,
                $COLUMN_INGREDIENTS TEXT NOT NULL
            )
        """.trimIndent()
        db.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }

    fun ajouterRecette(nom: String, ingredients: String): Long {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_NOM, nom)
            put(COLUMN_INGREDIENTS, ingredients)
        }
        return db.insert(TABLE_NAME, null, values)
    }

    fun getToutesRecettes(): List<Pair<String, String>> {
        val db = readableDatabase
        val cursor = db.query(TABLE_NAME, arrayOf(COLUMN_NOM, COLUMN_INGREDIENTS), null, null, null, null, null)
        val recettes = mutableListOf<Pair<String, String>>()
        while (cursor.moveToNext()) {
            val nom = cursor.getString(0)
            val ingredients = cursor.getString(1)
            recettes.add(Pair(nom, ingredients))
        }
        cursor.close()
        return recettes
    }
}