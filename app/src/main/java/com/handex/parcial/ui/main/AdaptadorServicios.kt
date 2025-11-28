package com.handex.parcial.ui.main

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.handex.parcial.databinding.ItemServiceBinding
import com.handex.parcial.modelos.Servicio

class AdaptadorServicios(
    private var lista: List<Servicio>,
    private val onClickServicio: (Servicio) -> Unit
) : RecyclerView.Adapter<AdaptadorServicios.ServicioViewHolder>() {

    inner class ServicioViewHolder(val binding: ItemServiceBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ServicioViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemServiceBinding.inflate(inflater, parent, false)
        return ServicioViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ServicioViewHolder, position: Int) {
        val servicio = lista[position]

        // Asignamos el nombre del servicio
        holder.binding.tvName.text = servicio.nombre

        // Cambiamos el color del fondo
        (holder.binding.root as android.widget.FrameLayout).background.setTint(
            ContextCompat.getColor(holder.itemView.context, servicio.colorRes)
        )

        // Mostramos u ocultamos la estrella de favorito
        if (servicio.esFavorito) {
            holder.binding.ivFavoriteStar.visibility = View.VISIBLE
        } else {
            holder.binding.ivFavoriteStar.visibility = View.GONE
        }

        // Configuramos la acción de clic
        holder.binding.root.setOnClickListener {
            onClickServicio(servicio)
        }
    }

    override fun getItemCount(): Int = lista.size

    // Función para actualizar la lista desde fuera (ya no es necesaria si recargamos en MainActivity)
    fun actualizarLista(nuevaLista: List<Servicio>) {
        lista = nuevaLista
        notifyDataSetChanged()
    }
}
