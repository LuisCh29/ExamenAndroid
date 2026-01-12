package com.luisdam.examenandroid.data.model

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.luisdam.examenandroid.databinding.ItemIncidenciaBinding

class IncidenciesAdapter(
    private val incidencies: List<AlumneIncidencia>
) : RecyclerView.Adapter<IncidenciesAdapter.IncidenciesViewHolder>() {

    inner class IncidenciesViewHolder(val binding: ItemIncidenciaBinding)
        : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): IncidenciesViewHolder {
        val binding = ItemIncidenciaBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return IncidenciesViewHolder(binding)
    }

    override fun onBindViewHolder(holder: IncidenciesViewHolder, position: Int) {
        val incidencia = incidencies[position]
        holder.binding.textNom.text = incidencia.nom
        holder.binding.textIncidencia.text = incidencia.descripcio
        holder.binding.textGravetatIncidencia.text = incidencia.categoria.name
    }

    override fun getItemCount(): Int = incidencies.size
}