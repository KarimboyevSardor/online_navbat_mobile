package com.sardor.onlinenavbat.utils

import com.sardor.onlinenavbat.models.QueueData
import com.sardor.onlinenavbat.models.QueueUserData
import com.sardor.onlinenavbat.models.ServicesData
import com.sardor.onlinenavbat.models.SignInInfoData

object Utils {
    var userData: SignInInfoData? = null
    var servicesList: MutableList<ServicesData> = mutableListOf()
    var queueUsersList: MutableList<QueueUserData> = mutableListOf()
    var queuesList: MutableList<QueueData> = mutableListOf()
}