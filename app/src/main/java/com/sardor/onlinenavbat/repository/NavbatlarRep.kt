package com.sardor.onlinenavbat.repository

import com.sardor.onlinenavbat.models.UpdateStatusData
import com.sardor.onlinenavbat.network.ApiService

class NavbatlarRep(val apiService: ApiService) {
    suspend fun navbatlar() = apiService.getAllQueue()

    suspend fun updateNavbat(id: Long, status: UpdateStatusData) = apiService.updateQueue(id, status)
}