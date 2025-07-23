package com.sardor.onlinenavbat.repository

import com.sardor.onlinenavbat.network.ApiService

class NavbatimRep(val apiService: ApiService) {
    suspend fun navbatim(user_id: Long) = apiService.getQueueId(user_id)
}