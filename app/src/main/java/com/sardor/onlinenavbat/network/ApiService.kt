package com.sardor.onlinenavbat.network

import com.sardor.onlinenavbat.models.AddServiceData
import com.sardor.onlinenavbat.models.GetQueue
import com.sardor.onlinenavbat.models.Mess
import com.sardor.onlinenavbat.models.QueueUserData
import com.sardor.onlinenavbat.models.QueuesData
import com.sardor.onlinenavbat.models.SendQueue
import com.sardor.onlinenavbat.models.ServicesData
import com.sardor.onlinenavbat.models.SignInInfoData
import com.sardor.onlinenavbat.models.SignInData
import com.sardor.onlinenavbat.models.SignUpData
import com.sardor.onlinenavbat.models.UpdateStatusData
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ApiService {
    @POST("api/auth/login")
    suspend fun signIn(@Body signInData: SignInData) : Response<SignInInfoData>

    @POST("api/auth/register")
    suspend fun signUp(@Body signUpData: SignUpData) : Response<SignInInfoData>

    @GET("api/services")
    suspend fun getServices() : Response<MutableList<ServicesData>>

    @GET("api/queues/user/{user_id}")
    suspend fun getQueueId(@Path("user_id") user_id: Long) : Response<MutableList<QueueUserData>>

    @POST("api/queues")
    suspend fun senQueue(@Body sendQueue: SendQueue) : Response<GetQueue>

    @GET("api/queues/user/all/{user_id}")
    suspend fun getHistoryQueue(@Path("user_id") user_id: Long) : Response<MutableList<QueueUserData>>

    @GET("api/queues")
    suspend fun getAllQueue() : Response<MutableList<QueuesData>>

    @PUT("api/queues/{id}")
    suspend fun updateQueue(@Path("id") id: Long, @Body updateStatusData: UpdateStatusData) : Response<Mess>

    @POST("api/services")
    suspend fun addServices(@Body addServiceData: AddServiceData) : Response<Mess>

    @PUT("api/services/{id}")
    suspend fun updateService(@Path("id") id:Long, @Body addServiceData: AddServiceData) : Response<Mess>

    @DELETE("api/services/{id}")
    suspend fun deleteService(@Path("id") id: Long) : Response<Mess>
}