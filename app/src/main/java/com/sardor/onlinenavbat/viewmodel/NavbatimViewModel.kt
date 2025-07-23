package com.sardor.onlinenavbat.viewmodel

import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sardor.onlinenavbat.models.QueueUserData
import com.sardor.onlinenavbat.network.ApiClient
import com.sardor.onlinenavbat.network.ApiService
import com.sardor.onlinenavbat.repository.NavbatimRep
import kotlinx.coroutines.launch

class NavbatimViewModel : ViewModel() {
    private val TAG = "NAVBATIMVIEWMODEL"
    val statusQueue = SingleLiveEvent<String>()
    val queues = SingleLiveEvent<MutableList<QueueUserData>>()

    suspend fun navbatim(user_id: Long) {
        val navbatimRep = NavbatimRep(ApiClient.getRetrofit().create(ApiService::class.java))
        viewModelScope.launch {
            try {
                val response = navbatimRep.navbatim(user_id)
                when (response.code()) {
                    200 -> {
                        statusQueue.value = "ok"
                        queues.value = response.body()
                    }

                    404 -> {
                        statusQueue.value = "Ma'lumot topilmadi."
                    }

                    else -> {
                        statusQueue.value = "Serverga ulanib bo'lmadi qayta uruning."
                    }
                }
            } catch (e: Exception) {
                Log.d(TAG, "navbatim: ${e.message}")
            }
        }
    }
}