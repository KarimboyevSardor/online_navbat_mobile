package com.sardor.onlinenavbat.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView.Adapter
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.sardor.onlinenavbat.databinding.SelectUiBinding
import com.sardor.onlinenavbat.models.ServicesData

class SelectedAdapter(var courses: MutableList<ServicesData>, val position1: Int, val onClick: (name: String, position: Int) -> Unit) : Adapter<SelectedAdapter.CourseAdapterVH>() {

    inner class CourseAdapterVH(val binding: SelectUiBinding) : ViewHolder(binding.root) {
        fun onBind(service: ServicesData, position: Int) {
            binding.nameTv.text = service.name
            binding.descTv.text = service.description
            binding.nameTv.setOnClickListener {
                onClick(service.name, position)

            }

            if (position1 == position && position1 != -1) {
                binding.nameTv.isChecked = true
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CourseAdapterVH {
        return CourseAdapterVH(SelectUiBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun getItemCount() = courses.size

    override fun onBindViewHolder(holder: CourseAdapterVH, position: Int) {
        holder.onBind(courses[position], position)
    }

}