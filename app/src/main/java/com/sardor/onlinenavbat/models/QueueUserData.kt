package com.sardor.onlinenavbat.models

data class QueueUserData(
    val date: String,
    val id: Int,
    val number: Int,
    val service_name: String,
    val status: String,
    val people_before: Long
)