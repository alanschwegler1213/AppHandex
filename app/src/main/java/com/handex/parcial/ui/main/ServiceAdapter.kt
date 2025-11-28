package com.handex.parcial.ui.main

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.handex.parcial.databinding.ItemServiceBinding
import com.handex.parcial.modelos.Servicio // IMPORTACIÓN CORREGIDA

class ServiceAdapter(private val items: List<Servicio>, private val onClick: (Servicio) -> Unit) :
    RecyclerView.Adapter<ServiceAdapter.VH>() {

    class VH(val binding: ItemServiceBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemServiceBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val servicio = items[position]

        // Asigna el nombre y el color de fondo como antes.
        holder.binding.tvName.text = servicio.nombre
        (holder.binding.root as android.widget.FrameLayout).background.setTint(
            ContextCompat.getColor(holder.itemView.context, servicio.colorRes)
        )

        // Muestra u oculta la estrella de favorito.
        if (servicio.esFavorito) {
            holder.binding.ivFavoriteStar.visibility = View.VISIBLE
        } else {
            holder.binding.ivFavoriteStar.visibility = View.GONE
        }

        // Configura la acción de clic.
        holder.itemView.setOnClickListener { onClick(servicio) }
    }

    override fun getItemCount(): Int = items.size
}
