package com.example.gestorcorreo.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.gestorcorreo.CustomAdapter
import com.example.gestorcorreo.Eventos
import com.example.gestorcorreo.Mensaje
import com.example.gestorcorreo.R


/**
 * A simple [Fragment] subclass.
 * Use the [ListadoFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class ListadoFragment : Fragment() {

    var listener: Eventos?=null
    private var dataset: MutableList<Mensaje>? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_listado, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        dataset = mutableListOf(
            Mensaje("Primer asunto","a@b.com","dest1@destino.com","Este es el detalle 1.")
            , Mensaje("Segundo asunto","b@b.com","dest2@destino.com","Este es el detalle 2.")
            , Mensaje("Tercero asunto","c@b.com","dest3@destino.com","Este es el detalle 3.")
            , Mensaje("Cuarto asunto","d@b.com","dest4@destino.com","Este es el detalle 4.")
            , Mensaje("Quinto asunto","e@b.com","dest5@destino.com","Este es el detalle 5.")
        )

        val customAdapter = CustomAdapter(dataset!!){
            listener?.onItemSeleccionado(it)
        }

        val recyclerView: RecyclerView? = view?.findViewById(R.id.recycler)
        recyclerView?.layoutManager = LinearLayoutManager(this.context)
        recyclerView?.adapter = customAdapter
    }

//    fun cargarListado(){
//
//    }

    fun setItemListener(seleccion: (Mensaje) -> Unit) {
        listener = object: Eventos {
            override fun onItemSeleccionado(item: Mensaje) {
                seleccion(item)
            }
        }
    }

}