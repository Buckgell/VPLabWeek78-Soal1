package com.example.vplabweek78_soal1.ui.view

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.vplabweek78_soal1.data.container.AppContainer
import com.example.vplabweek78_soal1.viewmodel.WeatherViewModel

@Composable
fun WeatherApplication() {
    val appContainer = remember { AppContainer() }
    val viewModel: WeatherViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                if (modelClass.isAssignableFrom(WeatherViewModel::class.java)) {
                    @Suppress("UNCHECKED_CAST")
                    return WeatherViewModel(appContainer.weatherRepository) as T
                }
                throw IllegalArgumentException("Unknown ViewModel class")
            }
        }
    )
    WeatherScreen(viewModel = viewModel)
}