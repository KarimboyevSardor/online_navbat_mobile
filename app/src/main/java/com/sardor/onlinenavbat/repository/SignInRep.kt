package com.sardor.onlinenavbat.repository

import com.sardor.onlinenavbat.models.SignInData
import com.sardor.onlinenavbat.network.ApiService

class SignInRep(val apiService: ApiService) {
    suspend fun signIn(signInData: SignInData) = apiService.signIn(signInData)
}