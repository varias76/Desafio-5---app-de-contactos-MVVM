package com.vinkarias.appdecontactos.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverter
import androidx.room.TypeConverters
import com.vinkarias.appdecontactos.model.Categoria
import com.vinkarias.appdecontactos.model.Contacto
import java.util.Date

@Database(entities = [Contacto::class, Categoria::class], version = 1, exportSchema = false)

abstract class ContactosDatabase : RoomDatabase() {

    abstract fun contactoDao(): ContactoDao
    abstract fun categoriaDao(): CategoriaDao

    companion object {
        @Volatile
        private var INSTANCE: ContactosDatabase? = null

        fun getDatabase(context: Context): ContactosDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ContactosDatabase::class.java,
                    "contactos_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}

// Convertidor para Room, ya que no puede guardar objetos Date directamente
class Converters {
    @TypeConverter
    fun fromTimestamp(value: Long?): Date? {
        return value?.let { Date(it) }
    }

    @TypeConverter
    fun dateToTimestamp(date: Date?): Long? {
        return date?.time
    }
}