package com.sardor.onlinenavbat.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sardor.onlinenavbat.models.AddServiceData
import com.sardor.onlinenavbat.models.ServicesData
import com.sardor.onlinenavbat.network.ApiClient
import com.sardor.onlinenavbat.network.ApiService
import com.sardor.onlinenavbat.repository.XizmatlarRep
import kotlinx.coroutines.launch

class XizmatlarViewModel : ViewModel() {

    private val TAG = "SERVICES_VIEW_MODEL"

    val serviceStatus = SingleLiveEvent<String>()
    val servicesList = SingleLiveEvent<MutableList<ServicesData>>()

    fun getServices() {
        viewModelScope.launch {
            try {
                val repository = XizmatlarRep(ApiClient.getRetrofit().create(ApiService::class.java))
                val response = repository.services()
                when (response.code()) {
                    200 -> {
                        servicesList.value = response.body()
                        serviceStatus.value = "ok"
                    }
                    else -> {
                        serviceStatus.value = "Xatolik: ${response.code()}"
                    }
                }
            } catch (e: Exception) {
                Log.e(TAG, "getServices: ${e.message}")
                serviceStatus.value = "Server xatosi"
            }
        }
    }

    fun addService(service: AddServiceData) {
        viewModelScope.launch {
            try {
                val repository = XizmatlarRep(ApiClient.getRetrofit().create(ApiService::class.java))
                val response = repository.addService(service)
                serviceStatus.value = if (response.code() == 201) "ok" else "Xizmat qo‘shilmadi"
                getServices() // refresh list
            } catch (e: Exception) {
                Log.e(TAG, "addService: ${e.message}")
                serviceStatus.value = "Server xatosi"
            }
        }
    }

    fun updateService(id: Long, service: AddServiceData) {
        viewModelScope.launch {
            try {
                val repository = XizmatlarRep(ApiClient.getRetrofit().create(ApiService::class.java))
                val response = repository.updateService(id, service)
                serviceStatus.value = if (response.code() == 200) "ok" else "Xizmat yangilanmadi"
                getServices() // refresh list
            } catch (e: Exception) {
                Log.e(TAG, "updateService: ${e.message}")
                serviceStatus.value = "Server xatosi"
            }
        }
    }

    fun deleteService(id: Long) {
        viewModelScope.launch {
            try {
                val repository = XizmatlarRep(ApiClient.getRetrofit().create(ApiService::class.java))
                val response = repository.deleteService(id)
                serviceStatus.value = if (response.code() == 200) "ok" else "Xizmat o‘chirilmadi"
                getServices() // refresh list
            } catch (e: Exception) {
                Log.e(TAG, "deleteService: ${e.message}")
                serviceStatus.value = "Server xatosi"
            }
        }
    }
}