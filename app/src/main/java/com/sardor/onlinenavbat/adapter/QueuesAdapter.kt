package com.sardor.onlinenavbat.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.sardor.onlinenavbat.databinding.QueueItemBinding
import com.sardor.onlinenavbat.models.QueuesData

class QueuesAdapter(
    private var queuesList: List<QueuesData>,
    val onClick: (queue: QueuesData) -> Unit
) : RecyclerView.Adapter<QueuesAdapter.QueueViewHolder>() {

    fun filter(queuesList: List<QueuesData>) {
        this.queuesList = queuesList
        notifyDataSetChanged()
    }

    inner class QueueViewHolder(val binding: QueueItemBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): QueueViewHolder {
        val binding = QueueItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return QueueViewHolder(binding)
    }

    override fun onBindViewHolder(holder: QueueViewHolder, position: Int) {
        val queue = queuesList[position]
        with(holder.binding) {
            tvServiceName.text = queue.service_name
            tvStatus.text = translateStatus(queue.status)
            tvFullname.text = queue.fullname
            tvPhone.text = queue.phone
            tvDate.text = queue.date
            tvNumber.text = "Navbat: #${queue.number}"

            when (queue.status.lowercase()) {
                "pending" -> tvStatus.setBackgroundColor(0xFFE65100.toInt()) // Orange
                "passed" -> tvStatus.setBackgroundColor(0xFF2E7D32.toInt()) // Green
                "currently_in_queue" -> tvStatus.setBackgroundColor(0xFFD32F2F.toInt()) // Red
                else -> tvStatus.setBackgroundColor(0xFF757575.toInt()) // Grey
            }
        }
        holder.itemView.setOnClickListener {
            onClick(queue)
        }
    }

    override fun getItemCount(): Int = queuesList.size

    private fun translateStatus(status: String): String {
        return when (status) {
            "pending" -> "Kutmoqda"
            "currently_in_queue" -> "Hozir navbatda"
            "passed" -> "Tugagan"
            else -> status
        }
    }
}