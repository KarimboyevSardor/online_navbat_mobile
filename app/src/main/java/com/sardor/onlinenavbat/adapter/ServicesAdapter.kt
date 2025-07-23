package com.sardor.onlinenavbat.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.sardor.onlinenavbat.databinding.ServiceItemBinding
import com.sardor.onlinenavbat.models.ServicesData

class ServicesAdapter(
    private val list: MutableList<ServicesData>,
    private val onDeleteClick: (ServicesData) -> Unit,
    private val onClick: (ServicesData) -> Unit
) : RecyclerView.Adapter<ServicesAdapter.ServiceViewHolder>() {

    inner class ServiceViewHolder(private val binding: ServiceItemBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(service: ServicesData) {
            binding.textViewServiceName.text = service.name
            binding.textViewServiceDescription.text = service.description
            binding.textViewCreatedAt.text = "Yaratilgan: ${service.created_at}"

            binding.buttonDeleteService.setOnClickListener {
                onDeleteClick(service)
            }

            binding.root.setOnClickListener {
                onClick(service)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ServiceViewHolder {
        val binding = ServiceItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ServiceViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ServiceViewHolder, position: Int) {
        holder.bind(list[position])
    }

    override fun getItemCount(): Int = list.size

}
