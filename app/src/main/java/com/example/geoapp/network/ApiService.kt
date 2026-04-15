package com.example.geoapp.network

import com.example.geoapp.model.Landmark
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("api.php")
    suspend fun getLandmarks(
        @Query("action") action: String = "get_landmarks",
        @Query("key") key: String
    ): List<Landmark>
}