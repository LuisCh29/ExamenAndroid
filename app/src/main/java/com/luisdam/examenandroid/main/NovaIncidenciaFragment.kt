package com.luisdam.examenandroid.main

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.luisdam.examenandroid.R
import com.luisdam.examenandroid.databinding.FragmentNovaIncidenciaBinding
import com.luisdam.examenandroid.viewmodel.IncidenciesViewModel
import kotlin.getValue

class LlistatFragment : Fragment() {

    private lateinit var binding: FragmentNovaIncidenciaBinding
    private val sharedViewModel: IncidenciesViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentNovaIncidenciaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        sharedViewModel.alumneSeleccionat.observe(viewLifecycleOwner) { alumne ->
            if (alumne != null) {
                binding.nom.text = alumne.nom
                binding.incidencia.text = alumne.incidencia
                binding.gravetat.text = alumne.incidencia.gravetat
            }
        }

        binding.btnAfegir.setOnClickListener {
            val nom = binding.nom.text.toString()
            val incidencia = binding.incidencia.text.toString()

            if (nom.isBlank() || incidencia.isBlank()) {
                Toast.makeText(requireContext(), "Cal omplir tots els camps", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            sharedViewModel.afegirIncidencia(nom, descripcio, gravetat)
            Toast.makeText(requireContext(), "Incidència afegida", Toast.LENGTH_SHORT).show()

            binding.nom.setText("")
            binding.incidencia.setText("")
        }

        binding.btnAnarIncidencies.setOnClickListener {
            findNavController().navigate(R.id.action_novaIncidencia_to_llistatIncidencies)
        }

    }
}
