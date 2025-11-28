package com.handex.parcial.ui.main

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.handex.parcial.database.DBHelper
import com.handex.parcial.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var dbHelper: DBHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        dbHelper = DBHelper(this)
        binding.rvServices.layoutManager = GridLayoutManager(this, 2)

        // 1. Configura el botón para abrir la pantalla de favoritos.
        binding.btnVerFavoritos.setOnClickListener {
            val intent = Intent(this, FavoritosActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()

        cargarYRefrescarServicios()
    }

    private fun cargarYRefrescarServicios() {
        val servicios = dbHelper.obtenerServicios()

        val adaptador = AdaptadorServicios(servicios) { servicio ->
            val nuevoEstado = !servicio.esFavorito
            dbHelper.actualizarFavorito(servicio.id, nuevoEstado)
            val mensaje = if (nuevoEstado) "añadido a favoritos" else "quitado de favoritos"
            Toast.makeText(this, "${servicio.nombre} $mensaje", Toast.LENGTH_SHORT).show()

            cargarYRefrescarServicios()
        }

        binding.rvServices.adapter = adaptador
    }
}
