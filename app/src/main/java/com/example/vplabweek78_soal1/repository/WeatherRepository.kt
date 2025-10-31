package com.example.vplabweek78_soal1.data.repository

import com.example.vplabweek78_soal1.data.dto.WeatherResponse
import com.example.vplabweek78_soal1.service.WeatherService
import retrofit2.HttpException
import java.io.IOException

class WeatherRepository(private val weatherService: WeatherService) {


    suspend fun getWeatherByCity(city: String): Result<WeatherResponse> {
        return try {
            val response = weatherService.getCurrentWeather(city)
            Result.success(response)
        } catch (e: HttpException) {
            Result.failure(e)
        } catch (e: IOException) {
            Result.failure(e)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}