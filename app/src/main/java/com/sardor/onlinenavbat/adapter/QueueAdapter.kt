package com.sardor.onlinenavbat.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.sardor.onlinenavbat.databinding.QueueRvItemBinding
import com.sardor.onlinenavbat.models.QueueUserData
import androidx.core.graphics.toColorInt

class QueueAdapter(
    private val queueList: List<QueueUserData>,
) : RecyclerView.Adapter<QueueAdapter.QueueViewHolder>() {

    inner class QueueViewHolder(val binding: QueueRvItemBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): QueueViewHolder {
        val binding = QueueRvItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return QueueViewHolder(binding)
    }

    override fun onBindViewHolder(holder: QueueViewHolder, position: Int) {
        val item = queueList[position]
        with(holder.binding) {
            textServiceName.text = item.service_name
            textDate.text = "Sana: ${item.date}"
            textNumber.text = "Navbat: #${item.number}"
            textPeopleBefore.text = "Oldinda: ${item.people_before} kishi"
            textStatus.text = "Holat: ${translateStatus(item.status)}"

            // Holat rangini sozlash
            val statusColor = when (item.status) {
                "pending" -> "#FF9800".toColorInt()
                "currently_in_queue" -> "#2196F3".toColorInt()
                "passed" -> "#9E9E9E".toColorInt()
                else -> Color.BLACK
            }
            textStatus.setTextColor(statusColor)
        }
    }

    override fun getItemCount(): Int = queueList.size

    private fun translateStatus(status: String): String {
        return when (status) {
            "pending" -> "Kutmoqda"
            "currently_in_queue" -> "Hozir navbatda"
            "passed" -> "Tugagan"
            else -> status
        }
    }
}
