package com.sardor.onlinenavbat.repository

import com.sardor.onlinenavbat.network.ApiService

class BarchasiRep(val apiService: ApiService) {
    suspend fun barchasi(user_id: Long) = apiService.getHistoryQueue(user_id)
}