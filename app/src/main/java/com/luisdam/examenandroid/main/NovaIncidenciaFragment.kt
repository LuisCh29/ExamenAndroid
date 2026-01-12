package com.luisdam.examenandroid.main

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.luisdam.examenandroid.R
import com.luisdam.examenandroid.data.model.CategoriaIncidencia
import com.luisdam.examenandroid.databinding.FragmentNovaIncidenciaBinding
import com.luisdam.examenandroid.viewmodel.IncidenciesViewModel

class NovaIncidenciaFragment : Fragment() {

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
        super.onViewCreated(view, savedInstanceState)

        binding.btnAfegir.setOnClickListener {
            val nom = binding.nom.text.toString()
            val descripcio = binding.incidencia.text.toString()

            val categoria = when (binding.radioGroupGravetat.checkedRadioButtonId) {
                R.id.radio_lleu -> CategoriaIncidencia.LLEU
                R.id.radio_greu -> CategoriaIncidencia.GREU
                else -> null
            }

            if (nom.isBlank() || descripcio.isBlank() || categoria == null) {
                Toast.makeText(requireContext(), "Cal omplir tots els camps", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            sharedViewModel.afegirIncidencia(nom, descripcio, categoria)
            Toast.makeText(requireContext(), "Incidència afegida", Toast.LENGTH_SHORT).show()

            binding.nom.setText("")
            binding.incidencia.setText("")
            binding.radioGroupGravetat.clearCheck()
        }
    }
}