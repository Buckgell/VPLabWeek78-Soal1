package com.example.vplabweek78_soal1.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.vplabweek78_soal1.data.dto.WeatherResponse
import com.example.vplabweek78_soal1.data.repository.WeatherRepository
import com.example.vplabweek78_soal1.ui.model.WeatherDisplayData
import com.example.vplabweek78_soal1.ui.model.WeatherUiState
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.text.SimpleDateFormat
import java.util.*

class WeatherViewModel(private val repository: WeatherRepository) : ViewModel() {

    var uiState by mutableStateOf(WeatherUiState())
        private set

    private val timeFormatter = SimpleDateFormat("hh:mm a", Locale.getDefault())
    private val dateFormatter = SimpleDateFormat("MMMM dd", Locale.getDefault())

    fun onCityChange(newCity: String) {
        uiState = uiState.copy(currentCityInput = newCity)
    }

    fun searchWeather() {
        if (uiState.currentCityInput.isBlank()) return
        uiState = uiState.copy(isLoading = true, error = null, displayData = null)

        viewModelScope.launch {
            val result = repository.getWeatherByCity(uiState.currentCityInput)
            result.fold(
                onSuccess = { response ->
                    val displayData = mapResponseToDisplayData(response)
                    uiState = uiState.copy(
                        isLoading = false,
                        displayData = displayData,
                        error = null,
                        currentCityInput = response.name
                    )
                },
                onFailure = { throwable ->
                    val errorMessage =
                        if (throwable is HttpException && throwable.code() == 404) "HTTP 404 Not Found" else "Oops! Something went wrong"
                    uiState =
                        uiState.copy(isLoading = false, displayData = null, error = errorMessage)
                }
            )
        }
    }

    private fun mapResponseToDisplayData(response: WeatherResponse): WeatherDisplayData {
        return WeatherDisplayData(
            cityName = response.name,
            formattedDate = dateFormatter.format(Date(response.dt * 1000L)),
            formattedUpdateTime = timeFormatter.format(Date(response.dt * 1000L)),
            temperature = "${response.main.temp.toInt()}°C",
            feelsLike = "${response.main.feels_like.toInt()}°",
            condition = response.weather.firstOrNull()?.main ?: "Clear",
            humidity = "${response.main.humidity}%",
            windSpeed = "${response.wind.speed.toInt()}km/h",
            pressure = "${response.main.pressure}hPa",
            cloudCover = "${response.clouds.all}%",
            sunriseTime = timeFormatter.format(Date(response.sys.sunrise * 1000L)),
            sunsetTime = timeFormatter.format(Date(response.sys.sunset * 1000L))
        )
    }
}