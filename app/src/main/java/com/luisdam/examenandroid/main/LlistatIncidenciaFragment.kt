package com.luisdam.examenandroid.main

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import com.luisdam.examenandroid.data.model.AlumneIncidencia
import com.luisdam.examenandroid.data.model.IncidenciesAdapter
import com.luisdam.examenandroid.databinding.FragmentLlistatIncidenciaBinding
import com.luisdam.examenandroid.viewmodel.IncidenciesViewModel

class LlistatIncidenciaFragment : Fragment() {

    private lateinit var binding: FragmentLlistatIncidenciaBinding
    private lateinit var adapter: IncidenciesAdapter
    private val sharedViewModel: IncidenciesViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentLlistatIncidenciaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = IncidenciesAdapter(emptyList()) { incidencia ->
            sharedViewModel.eliminarIncidencia(incidencia)
        }

        binding.recyclerIncidencies.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerIncidencies.adapter = adapter

        sharedViewModel.allIncidencies.observe(viewLifecycleOwner, Observer { entities ->
            val incidencies = convertirEntitiesAModelos(entities)
            adapter.updateList(incidencies)
        })

        binding.btnBuscar.setOnClickListener {
            val nom = binding.inputNom.text.toString()
            if (nom.isNotBlank()) {
                sharedViewModel.buscarIncidenciesPerNom(nom).observe(viewLifecycleOwner, Observer { entities ->
                    val incidencies = convertirEntitiesAModelos(entities)
                    adapter.updateList(incidencies)
                })
            } else {
                sharedViewModel.allIncidencies.observe(viewLifecycleOwner, Observer { entities ->
                    val incidencies = convertirEntitiesAModelos(entities)
                    adapter.updateList(incidencies)
                })
            }
        }
    }

    private fun convertirEntitiesAModelos(entities: List<com.luisdam.examenandroid.data.db.AlumneEntity>): List<AlumneIncidencia> {
        return entities.map { entity ->
            AlumneIncidencia(
                id = entity.id,
                nom = entity.nom,
                descripcio = entity.descripcio,
                categoria = entity.categoria
            )
        }
    }
}