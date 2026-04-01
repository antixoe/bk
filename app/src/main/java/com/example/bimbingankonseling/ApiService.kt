package com.example.bimbingankonseling

import retrofit2.Call
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.POST

interface ApiService {
    @FormUrlEncoded
    // Updated path to match http://localhost/bk-vsc-main/bk-vsc-main/login.php
    @POST("bk-vsc-main/bk-vsc-main/login.php")
    fun login(
        @Field("name") name: String,
        @Field("password") password: String
    ): Call<LoginResponse>
}
