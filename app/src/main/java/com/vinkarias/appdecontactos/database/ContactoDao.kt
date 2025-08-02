package com.vinkarias.appdecontactos.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.vinkarias.appdecontactos.model.Contacto

@Dao
interface ContactoDao {

    @Query("SELECT * FROM contactos WHERE nombre LIKE '%' || :query || '%' ORDER BY nombre ASC")
    fun search(query: String): LiveData<List<Contacto>>

    @Query("SELECT * FROM contactos WHERE categoriaId = :categoriaId ORDER BY nombre ASC")
    fun getByCategory(categoriaId: String): LiveData<List<Contacto>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(contacto: Contacto)

    @Update
    suspend fun update(contacto: Contacto)

    @Delete
    suspend fun delete(contacto: Contacto)

    @Query("DELETE FROM contactos")
    suspend fun deleteAll()
}