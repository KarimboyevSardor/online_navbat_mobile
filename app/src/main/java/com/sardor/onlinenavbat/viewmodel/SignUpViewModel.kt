package com.sardor.onlinenavbat.viewmodel

import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sardor.onlinenavbat.models.SignInInfoData
import com.sardor.onlinenavbat.models.SignUpData
import com.sardor.onlinenavbat.network.ApiClient
import com.sardor.onlinenavbat.network.ApiService
import com.sardor.onlinenavbat.repository.SignUpRep
import com.sardor.onlinenavbat.utils.Utils.userData
import kotlinx.coroutines.launch

class SignUpViewModel : ViewModel() {
    private val TAG = "SIGNUPVIEWMODEL"
    var signUp: SingleLiveEvent<SignInInfoData> = SingleLiveEvent()
    var status: SingleLiveEvent<String> = SingleLiveEvent()

    suspend fun signUp(signUpData: SignUpData) {
        val signUpRep = SignUpRep(ApiClient.getRetrofit().create(ApiService::class.java))
        viewModelScope.launch {
            try {
                val response = signUpRep.signUp(signUpData)
                when (response.code()) {
                    400 -> {
                        status.value = "Telefon raqam allaqachon mavjud"
                    }
                    201 -> {
                        status.value = "ok"
                        userData = response.body()
                    }
                    else -> {
                        status.value = "Server bilan aloqa yo'q qayta uruning."
                    }
                }
            } catch (e: Exception) {
                Log.d(TAG, "signUp: ${e.message}")
            }
        }
    }
}