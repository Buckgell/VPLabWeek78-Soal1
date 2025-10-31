package com.example.vplabweek78_soal1.ui.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.vplabweek78_soal1.R
import com.example.vplabweek78_soal1.ui.model.WeatherDisplayData

@Composable
fun WeatherDetail(data: WeatherDisplayData) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    )
    {
        Text(text = data.cityName, color = TextLight, fontSize = 28.sp)
        Text(text = data.formattedDate, color = TextLight, fontSize = 20.sp)
        Text(
            text = "Updated as of ${data.formattedUpdateTime}",
            color = TextSemiTransparent,
            fontSize = 12.sp
        )

        Spacer(Modifier.height(40.dp))

        WeatherConditionAndPanda(data.temperature, data.condition)

        Spacer(Modifier.height(40.dp))

        WeatherStatsGrid(data)

        Spacer(Modifier.height(30.dp))

        SunriseSunsetSection(data.sunriseTime, data.sunsetTime)

        Spacer(Modifier.height(16.dp))
    }
}

@Composable
fun WeatherConditionAndPanda(temperature: String, condition: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier.fillMaxWidth(0.8f)
    ) {
        Column {
            Text(text = condition, color = TextLight, fontSize = 32.sp)
            Text(text = temperature, color = TextLight, fontSize = 72.sp)
        }

        val pandaImageRes = when (condition) {
            "Rain" -> R.drawable.po_rain
            "Clouds" -> R.drawable.po_cloudy
            "Clear" -> R.drawable.po_coconut
            else -> R.drawable.starry_sky
        }

        Image(
            painter = painterResource(id = pandaImageRes),
            contentDescription = "Panda in $condition weather",
            modifier = Modifier.size(100.dp)
        )
    }
}

@Composable
fun WeatherStatsGrid(data: WeatherDisplayData) {
    val stats = listOf(
        Triple("HUMIDITY", data.humidity, R.drawable.humid),
        Triple("WIND", data.windSpeed, R.drawable.wind),
        Triple("FEELS LIKE", data.feelsLike, R.drawable.temperature),
        Triple("RAIN FALL", "0.0 mm", R.drawable.payung),
        Triple("PRESSURE", data.pressure, R.drawable.devices),
        Triple("CLOUD COVER", data.cloudCover, R.drawable.cloud)
    )

    Column(modifier = Modifier.fillMaxWidth(0.9f)) {
        stats.chunked(3).forEach { rowStats ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                rowStats.forEach { (label, value, iconResId) ->
                    WeatherStatCard(label, value, iconResId)
                }
            }
        }
    }
}

@Composable
fun RowScope.WeatherStatCard(label: String, value: String, iconResId: Int) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = CardBackground),
        modifier = Modifier
            .weight(1f)
            .height(100.dp)
            .padding(horizontal = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceAround
        ) {
            Icon(
                painter = painterResource(id = iconResId),
                contentDescription = label,
                tint = TextSemiTransparent,
                modifier = Modifier.size(24.dp)
            )

            Text(label, color = TextSemiTransparent, fontSize = 10.sp)
            Text(value, color = TextLight, fontSize = 18.sp)
        }
    }
}

@Composable
fun SunriseSunsetSection(sunriseTime: String, sunsetTime: String) {
    Row(
        modifier = Modifier.fillMaxWidth(0.8f),
        horizontalArrangement = Arrangement.SpaceAround
    ) {
        TimeStat(
            label = "SUNRISE",
            time = sunriseTime,
            iconResId = R.drawable.sun_up
        )
        TimeStat(
            label = "SUNSET",
            time = sunsetTime,
            iconResId = R.drawable.sun_down
        )
    }
}

@Composable
fun TimeStat(label: String, time: String, iconResId: Int) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(
            painter = painterResource(id = iconResId),
            contentDescription = label,
            tint = TextLight,
            modifier = Modifier.size(32.dp)
        )
        Spacer(Modifier.height(4.dp))
        Text(label, color = TextSemiTransparent, fontSize = 12.sp)
        Text(time, color = TextLight, fontSize = 16.sp)
    }
}