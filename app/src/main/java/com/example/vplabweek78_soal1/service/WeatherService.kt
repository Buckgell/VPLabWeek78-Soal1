package com.example.vplabweek78_soal1.service

import com.example.vplabweek78_soal1.data.dto.WeatherResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherService {


    @GET("weather")
    suspend fun getCurrentWeather(
        @Query("q") city: String,
        @Query("units") units: String = "metric"
    ): WeatherResponse
}