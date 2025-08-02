package com.vinkarias.appdecontactos.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.vinkarias.appdecontactos.databinding.ItemContactoBinding // Se genera automáticamente
import com.vinkarias.appdecontactos.model.Contacto

class ContactosAdapter(
    private val onClick: (Contacto) -> Unit
) : RecyclerView.Adapter<ContactosAdapter.ContactoViewHolder>() {

    private var contactos: List<Contacto> = emptyList()

    class ContactoViewHolder(val binding: ItemContactoBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContactoViewHolder {
        val binding = ItemContactoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ContactoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ContactoViewHolder, position: Int) {
        val contacto = contactos[position]
        holder.binding.contacto = contacto // Enlaza el objeto de datos con el layout XML
        holder.itemView.setOnClickListener { onClick(contacto) }
        holder.binding.executePendingBindings() // Actualiza las vistas
    }

    override fun getItemCount(): Int = contactos.size

    fun submitList(newList: List<Contacto>) {
        contactos = newList
        notifyDataSetChanged()
    }
}