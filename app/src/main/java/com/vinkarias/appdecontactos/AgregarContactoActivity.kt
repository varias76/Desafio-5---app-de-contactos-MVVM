package com.vinkarias.appdecontactos




import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.vinkarias.appdecontactos.database.ContactosDatabase
import com.vinkarias.appdecontactos.databinding.ActivityAgregarContactoBinding
import com.vinkarias.appdecontactos.model.Contacto
import com.vinkarias.appdecontactos.repository.ContactosRepository
import com.vinkarias.appdecontactos.viewmodel.AgregarContactoViewModel
import com.vinkarias.appdecontactos.viewmodel.AgregarContactoViewModelFactory

class AgregarContactoActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAgregarContactoBinding
    private lateinit var viewModel: AgregarContactoViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAgregarContactoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val database = ContactosDatabase.getDatabase(this)
        val repository = ContactosRepository(database.contactoDao(), database.categoriaDao())
        val factory = AgregarContactoViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory).get(AgregarContactoViewModel::class.java)

        binding.viewModel = viewModel
        binding.lifecycleOwner = this

        val contactoId = intent.getStringExtra("contactoId")
        if (contactoId != null) {
            // Modo Edición
            // Aquí necesitaríamos una forma de obtener el contacto por ID
            // y pasarlo al ViewModel
        } else {
            // Modo Agregar
            viewModel.setContacto(Contacto(nombre = "", telefono = "", email = "", categoriaId = null))
        }

        binding.btnSave.setOnClickListener {
            // Lógica de validación
            val contacto = viewModel.contacto.value
            if (contacto != null && contacto.nombre.isNotBlank() && contacto.telefono.isNotBlank()) {
                if (contactoId != null) {
                    viewModel.updateContacto(contacto)
                } else {
                    viewModel.saveContacto(contacto)
                }
                finish()
            } else {
                // Mostrar error de validación
            }
        }
    }
}