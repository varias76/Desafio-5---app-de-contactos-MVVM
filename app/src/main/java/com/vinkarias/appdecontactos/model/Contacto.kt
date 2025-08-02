package com.vinkarias.appdecontactos.model


import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date
import java.util.UUID

@Entity(tableName = "contactos")
data class Contacto(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),
    var nombre: String,
    var telefono: String,
    var email: String?,
    var categoriaId: String?,
    val fechaCreacion: Date = Date(),
    var fechaActualizacion: Date = Date()
)