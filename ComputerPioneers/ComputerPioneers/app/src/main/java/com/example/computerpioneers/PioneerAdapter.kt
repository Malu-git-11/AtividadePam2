package com.example.computerpioneers

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.computerpioneers.databinding.ItemPioneerBinding

class PioneerAdapter(private val items: List<Pioneer>) :
    RecyclerView.Adapter<PioneerAdapter.PioneerViewHolder>() {

    inner class PioneerViewHolder(private val binding: ItemPioneerBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(pioneer: Pioneer) {
            binding.textName.text = pioneer.name
            binding.textYears.text = pioneer.years
            binding.textDescription.text = pioneer.description
            binding.textGender.text = pioneer.gender

            if (pioneer.gender == "♀") {
                binding.textGender.setTextColor(
                    ContextCompat.getColor(binding.root.context, R.color.female_color)
                )
                binding.cardView.strokeColor =
                    ContextCompat.getColor(binding.root.context, R.color.female_color)
            } else {
                binding.textGender.setTextColor(
                    ContextCompat.getColor(binding.root.context, R.color.male_color)
                )
                binding.cardView.strokeColor =
                    ContextCompat.getColor(binding.root.context, R.color.male_color)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PioneerViewHolder {
        val binding = ItemPioneerBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return PioneerViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PioneerViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount() = items.size
}
