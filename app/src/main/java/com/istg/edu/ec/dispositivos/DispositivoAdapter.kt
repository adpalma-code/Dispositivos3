package com.istg.edu.ec.dispositivos

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class DispositivoAdapter(
    private val datos: MutableList<Dispositivo>,
    private val alTocar: (Dispositivo) -> Unit,
    private val alEliminar: (Dispositivo, Int) -> Unit
) : RecyclerView.Adapter<DispositivoAdapter.VH>() {

    class VH(v: View) : RecyclerView.ViewHolder(v) {
        val icono: ImageView = v.findViewById(R.id.ivIcono)
        val nombre: TextView = v.findViewById(R.id.tvNombre)
        val desc: TextView = v.findViewById(R.id.tvDescripcion)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_dispositivo_card, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(h: VH, position: Int) {
        val d = datos[position]
        h.icono.setImageResource(d.icono)
        h.nombre.text = d.nombre
        h.desc.text = d.descripcion

        h.itemView.setOnClickListener { alTocar(d) }

        h.itemView.setOnLongClickListener {
            val pos = h.bindingAdapterPosition
            if (pos != RecyclerView.NO_POSITION) {
                val eliminado = datos[pos]
                quitar(pos)
                alEliminar(eliminado, pos)
            }
            true
        }
    }

    override fun getItemCount() = datos.size

    fun agregar(d: Dispositivo) {
        datos.add(0, d)
        notifyItemInserted(0)
    }

    fun insertarEn(pos: Int, d: Dispositivo) {
        datos.add(pos, d)
        notifyItemInserted(pos)
    }

    fun quitar(pos: Int) {
        datos.removeAt(pos)
        notifyItemRemoved(pos)
    }
}