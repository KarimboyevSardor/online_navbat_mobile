package com.sardor.onlinenavbat.repository

import com.sardor.onlinenavbat.models.SignUpData
import com.sardor.onlinenavbat.network.ApiService

class SignUpRep(val apiService: ApiService) {
    suspend fun signUp(signUpData: SignUpData) = apiService.signUp(signUpData)
}