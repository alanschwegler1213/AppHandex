package com.handex.parcial.ui.main

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import com.handex.parcial.database.DBHelper
import com.handex.parcial.databinding.ActivityFavoritosBinding

class FavoritosActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFavoritosBinding
    private lateinit var dbHelper: DBHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFavoritosBinding.inflate(layoutInflater)
        setContentView(binding.root)

        dbHelper = DBHelper(this)

        binding.rvServiciosFavoritos.layoutManager = LinearLayoutManager(this)

        binding.ivArrowBack.setOnClickListener {
            finish()
        }
    }

    override fun onResume() {
        super.onResume()

        cargarFavoritos()
    }

    private fun cargarFavoritos() {

        val listaFavoritos = dbHelper.obtenerServiciosFavoritos()

        val adaptador = AdaptadorServicios(listaFavoritos) { servicio ->
            dbHelper.actualizarFavorito(servicio.id, false)
            cargarFavoritos()
        }

        binding.rvServiciosFavoritos.adapter = adaptador
    }
}
