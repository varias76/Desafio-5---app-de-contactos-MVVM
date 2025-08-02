package com.vinkarias.appdecontactos.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.vinkarias.appdecontactos.model.Contacto
import com.vinkarias.appdecontactos.repository.ContactosRepository
import kotlinx.coroutines.launch

class ContactosViewModel(private val repository: ContactosRepository) : ViewModel() {

    val allContactos: LiveData<List<Contacto>> = repository.allContactos

    fun searchContactos(query: String) {
        // El LiveData del repositorio ya se encarga de la reactividad.
        // Aquí podríamos manejar estados de carga si la búsqueda fuera más compleja.
        repository.searchContactos(query)
    }

    fun deleteContacto(contacto: Contacto) {
        viewModelScope.launch {
            repository.deleteContacto(contacto)
        }
    }
}

class ContactosViewModelFactory(private val repository: ContactosRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ContactosViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ContactosViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}