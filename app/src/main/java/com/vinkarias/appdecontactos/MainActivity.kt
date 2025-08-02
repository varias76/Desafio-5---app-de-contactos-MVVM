package com.vinkarias.appdecontactos


import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.vinkarias.appdecontactos.adapter.ContactosAdapter
import com.vinkarias.appdecontactos.database.ContactosDatabase
import com.vinkarias.appdecontactos.databinding.ActivityMainBinding
import com.vinkarias.appdecontactos.model.Contacto
import com.vinkarias.appdecontactos.repository.ContactosRepository
import com.vinkarias.appdecontactos.viewmodel.ContactosViewModel
import com.vinkarias.appdecontactos.viewmodel.ContactosViewModelFactory

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: ContactosViewModel
    private lateinit var contactosAdapter: ContactosAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val database = ContactosDatabase.getDatabase(this)
        val repository = ContactosRepository(database.contactoDao(), database.categoriaDao())
        val factory = ContactosViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory).get(ContactosViewModel::class.java)

        contactosAdapter = ContactosAdapter { contacto ->
            val intent = Intent(this, AgregarContactoActivity::class.java).apply {
                putExtra("Id", contacto.id)
            }
            startActivity(intent)
        }
        binding.rvContactos.adapter = contactosAdapter
        binding.rvContactos.layoutManager = LinearLayoutManager(this)

        viewModel.allContactos.observe(this) { contactos ->
            contactosAdapter.submitList(contactos)
        }

        binding.fabAdd.setOnClickListener {
            val intent = Intent(this, AgregarContactoActivity::class.java)
            startActivity(intent)
        }

        binding.etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val query = s.toString()
                viewModel.searchContactos(query)
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }
}