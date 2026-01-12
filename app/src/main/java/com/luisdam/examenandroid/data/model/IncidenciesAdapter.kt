package com.luisdam.examenandroid.data.model

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.luisdam.examenandroid.databinding.ItemIncidenciaBinding

class IncidenciesAdapter(
    private val notes: List<AlumneIncidencia>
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
        val incidencies = incidencies[position]
        holder.binding.textNom.text = nom.incidencies
        holder.binding.textIncidencia.text = incidencies.toString()
        holder.binding.textGravetatIncidencia.text = CategoriaIncidencia.entries
    }

    override fun getItemCount(): Int = notes.size
}