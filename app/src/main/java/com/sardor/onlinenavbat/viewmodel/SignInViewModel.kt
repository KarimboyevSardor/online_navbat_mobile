package com.sardor.onlinenavbat.viewmodel

import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sardor.onlinenavbat.models.SignInInfoData
import com.sardor.onlinenavbat.models.SignInData
import com.sardor.onlinenavbat.network.ApiClient
import com.sardor.onlinenavbat.network.ApiService
import com.sardor.onlinenavbat.repository.SignInRep
import com.sardor.onlinenavbat.utils.Utils.userData
import kotlinx.coroutines.launch

class SignInViewModel : ViewModel() {
    private val TAG = "SIGNINVIEWMODEL"
    var signInData: SingleLiveEvent<SignInInfoData> = SingleLiveEvent()
    var status: SingleLiveEvent<String> = SingleLiveEvent()

    suspend fun signIn(signInData: SignInData) {
        val signInRep = SignInRep(ApiClient.getRetrofit().create(ApiService::class.java))
        viewModelScope.launch {
            try {
                val response = signInRep.signIn(signInData)
                when (response.code()) {
                    404 -> {
                        status.value = "Foydalanuvchi topilmadi"
                    }
                    400 -> {
                        status.value = "Parol noto‘g‘ri"
                    }
                    200 -> {
                        status.value = "ok"
                        this@SignInViewModel.signInData.value = response.body()
                        userData = response.body()
                    }
                    else -> {
                        status.value = "Server bilan aloqa yo'q qayta uruning."
                    }
                }
            } catch (e: Exception) {
                Log.d(TAG, "signIn: ${e.message}")
            }
        }
    }
}