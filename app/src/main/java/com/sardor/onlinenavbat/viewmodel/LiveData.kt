package com.sardor.onlinenavbat.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.sardor.onlinenavbat.models.QueueData
import com.sardor.onlinenavbat.models.QueueUserData
import com.sardor.onlinenavbat.models.ServicesData

class LiveData : ViewModel() {
    var queuesLiveData: MutableLiveData<MutableList<QueueData>> = MutableLiveData()
    var queueUsersLiveData: MutableLiveData<MutableList<QueueUserData>> = MutableLiveData()
    var servicesLiveData: MutableLiveData<MutableList<ServicesData>> = MutableLiveData()

    fun queuesGet() : MutableLiveData<MutableList<QueueData>> {
        return queuesLiveData
    }

    fun queueUserGet() : MutableLiveData<MutableList<QueueUserData>> {
        return queueUsersLiveData
    }

    fun serviceGet() : MutableLiveData<MutableList<ServicesData>> {
        return servicesLiveData
    }
}