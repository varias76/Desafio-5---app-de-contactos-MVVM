package com.vinkarias.appdecontactos.viewmodel


import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.vinkarias.appdecontactos.model.Contacto
import com.vinkarias.appdecontactos.repository.ContactosRepository
import kotlinx.coroutines.launch

class AgregarContactoViewModel(private val repository: ContactosRepository) : ViewModel() {

    private val _contacto = MutableLiveData<Contacto>()
    val contacto: LiveData<Contacto> = _contacto

    fun setContacto(contacto: Contacto) {
        _contacto.value = contacto
    }

    fun saveContacto(contacto: Contacto) {
        viewModelScope.launch {
            repository.insertContacto(contacto)
        }
    }

    fun updateContacto(contacto: Contacto) {
        viewModelScope.launch {
            repository.updateContacto(contacto)
        }
    }
}

class AgregarContactoViewModelFactory(private val repository: ContactosRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AgregarContactoViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return AgregarContactoViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}