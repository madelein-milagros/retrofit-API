package com.ramos.semana10_servicios.data.remote

import com.ramos.semana10_servicios.data.model.User
import retrofit2.http.GET

interface ApiService {


    @GET("users")
    suspend fun getUsers(): List<User>

}