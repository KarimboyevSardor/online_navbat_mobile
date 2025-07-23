package com.sardor.onlinenavbat.repository

import com.sardor.onlinenavbat.models.AddServiceData
import com.sardor.onlinenavbat.network.ApiService

class XizmatlarRep(val apiService: ApiService) {
    suspend fun services() = apiService.getServices()

    suspend fun updateService(id: Long, addServiceData: AddServiceData) = apiService.updateService(id, addServiceData)

    suspend fun addService(addServiceData: AddServiceData) = apiService.addServices(addServiceData)

    suspend fun deleteService(id: Long) = apiService.deleteService(id)

}