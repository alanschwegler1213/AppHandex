package com.handex.parcial.database

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.handex.parcial.R
import com.handex.parcial.modelos.Servicio

class DBHelper(context: Context):
    SQLiteOpenHelper(context,
            "handex_parcial.db",
            null,
            2) {

    override fun onCreate(db: SQLiteDatabase) {

        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS usuarios (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                email TEXT UNIQUE NOT NULL,
                password_hash TEXT NOT NULL
            )
            """.trimIndent()
        )

        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS servicios (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nombre TEXT NOT NULL,
                color_res INTEGER NOT NULL,
                es_favorito INTEGER NOT NULL DEFAULT 0
            )
            """.trimIndent()
        )

        insertarServiciosIniciales(db)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {

        if (oldVersion < 2) {
            db.execSQL(
                """
                CREATE TABLE IF NOT EXISTS servicios (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nombre TEXT NOT NULL,
                    color_res INTEGER NOT NULL,
                    es_favorito INTEGER NOT NULL DEFAULT 0
                )
                """.trimIndent()
            )
            insertarServiciosIniciales(db)
        }
    }

    fun insertarUsuarioPorDefecto(email: String, passHash: String) {
        val db = writableDatabase
        db.rawQuery("SELECT id FROM usuarios WHERE email=?",
                    arrayOf(email)).use { cursor ->
            if (!cursor.moveToFirst()) {
                val cv = ContentValues()
                cv.put("email", email)
                cv.put("password_hash", passHash)
                db.insert("usuarios", null, cv)
            }
        }
    }

    fun verificarUsuario(email: String, passHash: String): Boolean {
        val db = readableDatabase
        db.rawQuery(
            "SELECT id FROM usuarios WHERE email=? AND password_hash=? LIMIT 1",
            arrayOf(email, passHash)
        ).use { cursor ->
            return cursor.moveToFirst()
        }
    }


    private fun insertarServiciosIniciales(db: SQLiteDatabase) {

        fun insertarServicio(nombre: String, colorRes: Int) {
            val cv = ContentValues()
            cv.put("nombre", nombre)
            cv.put("color_res", colorRes)
            cv.put("es_favorito", 0)
            db.insert("servicios", null, cv)
        }

        insertarServicio("Plomería", R.color.service_blue)
        insertarServicio("Electricista", R.color.service_yellow)
        insertarServicio("Cerrajería", R.color.service_green)
        insertarServicio("Herrería", R.color.service_red)
        insertarServicio("Carpintería", R.color.service_orange)
        insertarServicio("Pintor", R.color.service_purple)
    }

    fun obtenerServicios(): List<Servicio> {
        val lista = mutableListOf<Servicio>()
        val db = readableDatabase

        db.rawQuery(
            "SELECT id, nombre, color_res, es_favorito FROM servicios",
            null
        ).use { cursor ->
            while (cursor.moveToNext()) {
                val id = cursor.getInt(0)
                val nombre = cursor.getString(1)
                val color = cursor.getInt(2)
                val favorito = cursor.getInt(3) == 1

                lista.add(Servicio(id, nombre, color, favorito))
            }
        }
        return lista
    }

    fun obtenerServiciosFavoritos(): List<Servicio> {
        val lista = mutableListOf<Servicio>()
        val db = readableDatabase

        db.rawQuery(
            "SELECT id, nombre, color_res, es_favorito FROM servicios WHERE es_favorito = 1",
            null
        ).use { cursor ->
            while (cursor.moveToNext()) {
                val id = cursor.getInt(0)
                val nombre = cursor.getString(1)
                val color = cursor.getInt(2)
                val favorito = cursor.getInt(3) == 1

                lista.add(Servicio(id, nombre, color, favorito))
            }
        }
        return lista
    }

    fun actualizarFavorito(idServicio: Int, esFavorito: Boolean) {
        val cv = ContentValues()
        cv.put("es_favorito", if (esFavorito) 1 else 0)

        val db = writableDatabase
        db.update("servicios", cv, "id = ?", arrayOf(idServicio.toString()))
    }
}
