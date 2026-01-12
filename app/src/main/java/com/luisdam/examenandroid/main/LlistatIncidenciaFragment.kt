package com.luisdam.examenandroid.main

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.luisdam.examenandroid.R
import com.luisdam.examenandroid.databinding.FragmentLlistatIncidenciaBinding
import com.luisdam.examenandroid.viewmodel.IncidenciesViewModel
import kotlin.getValue

class LlistatIncidenciaFragment : Fragment () {

    private lateinit var binding: FragmentLlistatIncidenciaBinding
    private val sharedViewModel: IncidenciesViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentLlistatIncidenciaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        binding.btnBuscar.setOnClickListener {
            val nom = binding.inputNom.text.toString()

            val incidencies = sharedViewModel.buscarIncidenciesPerNom(nom)

            binding.recyclerIncidencies.layoutManager = LinearLayoutManager(requireContext())
            binding.recyclerIncidencies.adapter = IncidenciesAdapter(incidencies)
        }
    }

}