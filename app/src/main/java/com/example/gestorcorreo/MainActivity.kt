package com.example.gestorcorreo

import android.content.Intent
import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.gestorcorreo.fragments.DetalleFragment
import com.example.gestorcorreo.fragments.ListadoFragment

class MainActivity : AppCompatActivity() {

    private var fragment_detalle: DetalleFragment? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        val fragment_listado = supportFragmentManager.findFragmentById(R.id.frgListado) as ListadoFragment

        fragment_listado.setItemListener { mensaje->

            if(isPortrait()){
                val intent = Intent(this@MainActivity, DetalleActivity::class.java)
                intent.putExtra("objeto",mensaje)
                startActivity(intent)

            }else{
                val fragmentDetalle = supportFragmentManager.findFragmentById(R.id.frgDetalle) as DetalleFragment
                fragmentDetalle.cargarMensaje(mensaje.cuerpo)
            }

            }


        //fragment_listado.cargarListado()

    }

    private fun isPortrait():Boolean{
        return resources.configuration.orientation == Configuration.ORIENTATION_PORTRAIT
    }
}