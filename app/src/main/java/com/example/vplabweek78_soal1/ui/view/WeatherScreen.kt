package com.example.vplabweek78_soal1.ui.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.vplabweek78_soal1.R
import com.example.vplabweek78_soal1.ui.model.WeatherUiState
import com.example.vplabweek78_soal1.viewmodel.WeatherViewModel


val TextLight = Color.White
val TextSemiTransparent = Color.White.copy(alpha = 0.7f)
val CardBackground = Color.White.copy(alpha = 0.15f)

@Composable
fun WeatherScreen(viewModel: WeatherViewModel) {
    WeatherScreenContent(
        state = viewModel.uiState,
        onCityChange = viewModel::onCityChange,
        onSearch = viewModel::searchWeather
    )
}

@Composable
fun WeatherScreenContent(
    state: WeatherUiState,
    onCityChange: (String) -> Unit,
    onSearch: () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.starry_sky),
            contentDescription = "Background Image",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Scaffold(
            topBar = {
                SearchBarSection(
                    city = state.currentCityInput,
                    onCityChange = onCityChange,
                    onSearch = onSearch
                )
            },
            containerColor = Color.Transparent
        ) { paddingValues ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                item {
                    when {
                        state.isLoading -> LoadingState()
                        state.error != null -> ErrorState(message = state.error)
                        state.displayData != null -> WeatherDetail(data = state.displayData)
                        else -> InitialState()
                    }
                }
            }
        }
    }
}

@Composable
fun SearchBarSection(city: String, onCityChange: (String) -> Unit, onSearch: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        OutlinedTextField(
            value = city,
            onValueChange = onCityChange,
            placeholder = { Text("Enter city name...", color = TextSemiTransparent) },
            leadingIcon = { Icon(Icons.Default.Search, "Search Icon", tint = TextSemiTransparent) },
            modifier = Modifier.weight(1f),
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = TextLight,
                unfocusedBorderColor = TextSemiTransparent,
                focusedContainerColor = CardBackground,
                unfocusedContainerColor = CardBackground,
                focusedTextColor = TextLight,
                unfocusedTextColor = TextLight,
                cursorColor = TextLight,
                focusedLeadingIconColor = TextLight,
                unfocusedLeadingIconColor = TextSemiTransparent
            )
        )
        Spacer(Modifier.width(8.dp))
        Button(
            onClick = onSearch,
            colors = ButtonDefaults.buttonColors(containerColor = CardBackground),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Icon(
                Icons.Default.Search,
                "Search Button",
                modifier = Modifier.size(20.dp),
                tint = TextLight
            )
            Spacer(Modifier.width(8.dp))
            Text("Search", color = TextLight)
        }
    }
}