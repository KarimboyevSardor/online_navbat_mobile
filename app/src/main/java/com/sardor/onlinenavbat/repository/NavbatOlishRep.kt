package com.sardor.onlinenavbat.repository

import com.sardor.onlinenavbat.models.SendQueue
import com.sardor.onlinenavbat.network.ApiService

class NavbatOlishRep(val apiService: ApiService) {
    suspend fun getServices() = apiService.getServices()

    suspend fun sendQueue(sendQueue: SendQueue) = apiService.senQueue(sendQueue)
}