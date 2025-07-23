package com.sardor.onlinenavbat.viewmodel

import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sardor.onlinenavbat.models.QueuesData
import com.sardor.onlinenavbat.models.UpdateStatusData
import com.sardor.onlinenavbat.network.ApiClient
import com.sardor.onlinenavbat.network.ApiService
import com.sardor.onlinenavbat.repository.NavbatlarRep
import kotlinx.coroutines.launch

class NavbatlarViewModel : ViewModel() {
    private val TAG = "NAVBATLARIMVIEWMODEL"
    val statusQueue = SingleLiveEvent<String>()
    val queues = SingleLiveEvent< MutableList<QueuesData>>()
    val statusUpdate = SingleLiveEvent<String>()

    suspend fun navbatlar() {
        val navbatlar = NavbatlarRep(ApiClient.getRetrofit().create(ApiService::class.java))
        viewModelScope.launch {
            try {
                val response = navbatlar.navbatlar()
                when (response.code()) {
                    404 -> {
                        statusQueue.value = "Navbatlar olinmadi"
                    }

                    200 -> {
                        statusQueue.value = "ok"
                        queues.value = response.body()
                    }

                    else -> {
                        statusQueue.value = "Server bilan ulanib bo'lmadi qayta uruning."
                    }
                }
            } catch (e: Exception) {
                Log.d(TAG, "navbatlar: ${e.message}")
            }
        }
    }

    suspend fun updateNavbat(id: Long, status: UpdateStatusData) {
        val navbatlar = NavbatlarRep(ApiClient.getRetrofit().create(ApiService::class.java))
        viewModelScope.launch {
            try {
                val response = navbatlar.updateNavbat(id, status)
                when (response.code()) {
                    200 -> {
                        statusQueue.value = "ok"
                        navbatlar()
                    }

                    else -> {
                        statusQueue.value = "Server bilan ulanib bo'lmadi qayta uruning."
                    }
                }
            } catch (e: Exception) {
                Log.d(TAG, "updateNavbat: ${e.message}")
            }
        }
    }
}