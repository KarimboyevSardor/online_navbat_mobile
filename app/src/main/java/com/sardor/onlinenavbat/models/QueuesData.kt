package com.sardor.onlinenavbat.models

data class QueuesData(
    val date: String,
    val fullname: String,
    val id: Long,
    val number: Long,
    val phone: String,
    val service_name: String,
    var status: String
)