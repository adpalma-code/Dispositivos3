package com.istg.edu.ec.dispositivos

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    private lateinit var rv: RecyclerView
    private lateinit var btnModo: MaterialButton
    private lateinit var tvTitulo: TextView
    private lateinit var adaptador: DispositivoAdapter
    private var enLista = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left + 32, systemBars.top + 32, systemBars.right + 32, systemBars.bottom + 32)
            insets
        }

        rv = findViewById(R.id.rvDispositivos)
        btnModo = findViewById(R.id.btnModo)
        tvTitulo = findViewById(R.id.tvTitulo)
        val etNuevo = findViewById<EditText>(R.id.etNuevo)

        adaptador = DispositivoAdapter(
            datos = Catalogo.dispositivos.toMutableList(),
            alTocar = { d ->
                startActivity(Intent(this, DetalleActivity::class.java).apply {
                    putExtra(DetalleActivity.EXTRA_NOMBRE, d.nombre)
                    putExtra(DetalleActivity.EXTRA_DESCRIPCION, d.descripcion)
                    putExtra(DetalleActivity.EXTRA_ICONO, d.icono)
                })
            },
            alEliminar = { eliminado, pos ->
                actualizarTitulo()
                Snackbar.make(rv, "${eliminado.nombre} eliminado", Snackbar.LENGTH_LONG)
                    .setAction("Deshacer") {
                        adaptador.insertarEn(pos, eliminado)
                        actualizarTitulo()
                    }.show()
            }
        )

        rv.adapter = adaptador
        actualizarTitulo()

        enLista = savedInstanceState?.getBoolean("enLista", true) ?: true
        aplicarModo()

        btnModo.setOnClickListener {
            enLista = !enLista
            aplicarModo()
        }

        findViewById<MaterialButton>(R.id.btnAgregar).setOnClickListener {
            val nombre = etNuevo.text.toString().trim()
            if (nombre.isEmpty()) {
                etNuevo.error = getString(R.string.pista_nuevo)
                return@setOnClickListener
            }
            adaptador.agregar(
                Dispositivo(nombre, getString(R.string.descripcion_nueva), android.R.drawable.ic_menu_call)
            )
            rv.scrollToPosition(0)
            etNuevo.text.clear()
            actualizarTitulo()
        }
    }

    private fun actualizarTitulo() {
        tvTitulo.text = "Dispositivos (${adaptador.itemCount})"
    }

    private fun aplicarModo() {
        rv.layoutManager = if (enLista) {
            LinearLayoutManager(this)
        } else {
            GridLayoutManager(this, resources.getInteger(R.integer.columnas))
        }
        btnModo.text = getString(if (enLista) R.string.ver_cuadricula else R.string.ver_lista)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putBoolean("enLista", enLista)
    }
}