package com.vinkarias.appdecontactos.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.vinkarias.appdecontactos.model.Categoria

@Dao
interface CategoriaDao {
    @Query("SELECT * FROM categorias ORDER BY nombre ASC")
    fun getAll(): LiveData<List<Categoria>>

    @Insert
    suspend fun insert(categoria: Categoria)

    @Query("DELETE FROM categorias WHERE id = :id")
    suspend fun deleteById(id: String)
}