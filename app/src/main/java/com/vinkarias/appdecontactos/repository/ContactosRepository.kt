package com.vinkarias.appdecontactos.repository


import androidx.lifecycle.LiveData
import com.vinkarias.appdecontactos.database.CategoriaDao
import com.vinkarias.appdecontactos.database.ContactoDao
import com.vinkarias.appdecontactos.model.Categoria
import com.vinkarias.appdecontactos.model.Contacto

class ContactosRepository(private val contactoDao: ContactoDao, private val categoriaDao: CategoriaDao) {

    // Contactos
    val allContactos: LiveData<List<Contacto>> = contactoDao.getAll()
    suspend fun insertContacto(contacto: Contacto) {
        contactoDao.insert(contacto)
    }
    suspend fun updateContacto(contacto: Contacto) {
        contactoDao.update(contacto)
    }
    suspend fun deleteContacto(contacto: Contacto) {
        contactoDao.delete(contacto)
    }
    fun searchContactos(query: String): LiveData<List<Contacto>> {
        val formattedQuery = "%$query%" // Formatear para la búsqueda LIKE
        return contactoDao.search(formattedQuery)
    }

    // Categorias
    val allCategorias: LiveData<List<Categoria>> = categoriaDao.getAll()
    suspend fun insertCategoria(categoria: Categoria) {
        categoriaDao.insert(categoria)
    }
    suspend fun deleteCategoriaById(id: String) {
        categoriaDao.deleteById(id)
    }
}