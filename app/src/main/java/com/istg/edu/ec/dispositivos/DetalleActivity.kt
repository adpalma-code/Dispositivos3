package com.istg.edu.ec.dispositivos

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetalleActivity : AppCompatActivity() {
    companion object {
        const val EXTRA_NOMBRE = "extra_nombre"
        const val EXTRA_DESCRIPCION = "extra_descripcion"
        const val EXTRA_ICONO = "extra_icono"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle)

        findViewById<TextView>(R.id.tvDetalleNombre).text = intent.getStringExtra(EXTRA_NOMBRE)
        findViewById<TextView>(R.id.tvDetalleDescripcion).text = intent.getStringExtra(EXTRA_DESCRIPCION)
        findViewById<ImageView>(R.id.ivDetalleIcono).setImageResource(
            intent.getIntExtra(EXTRA_ICONO, android.R.drawable.ic_menu_call)
        )
    }
}