package com.sardor.onlinenavbat.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sardor.onlinenavbat.models.SendQueue
import com.sardor.onlinenavbat.network.ApiClient
import com.sardor.onlinenavbat.network.ApiService
import com.sardor.onlinenavbat.repository.NavbatOlishRep
import com.sardor.onlinenavbat.utils.Utils.servicesList
import kotlinx.coroutines.launch

class NavbatOlishViewModel : ViewModel() {
    private val TAG = "NAVBATOLISHVIEWMODEL"
    val statusService = SingleLiveEvent<String>()
    val statusQueue = SingleLiveEvent<String>()
    fun services() {
        val navbatOlishRep = NavbatOlishRep(ApiClient.getRetrofit().create(ApiService::class.java))
        viewModelScope.launch {
            try {
                val response = navbatOlishRep.getServices()
                when (response.code()) {
                    404 -> {
                        statusService.value = "Xizmatlar topilmadi"
                    }
                    200 -> {
                        statusService.value = "ok"
                        servicesList = response.body()!!
                    }
                    else -> {
                        statusService.value = "Server bilan ulanib bo'lmadi qayta uruning."
                    }
                }
            } catch (e: Exception) {
                Log.d(TAG, "services: ${e.message}")
            }
        }
    }

    fun sendQueue(sendQueue: SendQueue) {
        val navbatOlishRep = NavbatOlishRep(ApiClient.getRetrofit().create(ApiService::class.java))
        viewModelScope.launch {
            try {
                val response = navbatOlishRep.sendQueue(sendQueue)
                when (response.code()) {
                    201 -> {
                        statusQueue.value = "ok"
                    }

                    else -> {
                        statusService.value = "Server bilan bog'lanib bo'lmadi qayta uruning."
                    }
                }
            } catch (e: Exception) {
                Log.d(TAG, "sendQueue: ${e.message}")
            }
        }
    }

}