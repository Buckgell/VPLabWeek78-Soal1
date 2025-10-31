package com.example.vplabweek78_soal1.ui.model

data class WeatherDisplayData(
    val cityName: String,
    val formattedDate: String,
    val formattedUpdateTime: String,
    val temperature: String,
    val feelsLike: String,
    val condition: String,
    val humidity: String,
    val windSpeed: String,
    val pressure: String,
    val cloudCover: String,
    val sunriseTime: String,
    val sunsetTime: String
)

data class WeatherUiState(
    val isLoading: Boolean = false,
    val displayData: WeatherDisplayData? = null,
    val error: String? = null,
    val currentCityInput: String = ""
)