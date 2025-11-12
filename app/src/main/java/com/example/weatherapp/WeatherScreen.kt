package com.example.weatherapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.weatherapp.data.WeatherResponse
import com.example.weatherapp.network.RetrofitInstance
import kotlinx.coroutines.launch

@Composable
fun WeatherScreen() {
    fun getWeatherIcon(iconCode: String): Int {
        return when (iconCode) {
            "01d" -> R.drawable.icon_01d
            "01n" -> R.drawable.icon_01n
            "02d" -> R.drawable.icon_02d
            "02n" -> R.drawable.icon_02n
            "03d" -> R.drawable.icon_03d
            "03n" -> R.drawable.icon_03n
            "04d" -> R.drawable.icon_04d
            "04n" -> R.drawable.icon_04n
            "09d" -> R.drawable.icon_09d
            "09n" -> R.drawable.icon_09n
            "10d" -> R.drawable.icon_10d
            "10n" -> R.drawable.icon_10n
            "11d" -> R.drawable.icon_11d
            "11n" -> R.drawable.icon_11n
            "13d" -> R.drawable.icon_13d
            "13n" -> R.drawable.icon_13n
            "50d" -> R.drawable.icon_50d
            "50n" -> R.drawable.icon_50n
            else -> R.drawable.icon_01d
        }
    }

    var city by remember { mutableStateOf("Ostrava") }
    var weatherData by remember { mutableStateOf<WeatherResponse?>(null) }
    var isLoading by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    val apiKey = "35d9aaae91447c9375ee1661caf1cb9d"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Weather",
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        // temperature card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    "Temperature",
                    fontSize = 20.sp,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = if (weatherData != null)
                        "${weatherData!!.main.temp}°C"
                    else "---",
                    fontSize = 48.sp,
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        // description card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    "Description",
                    fontSize = 20.sp,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = weatherData?.weather?.firstOrNull()?.description ?: "---",
                    fontSize = 24.sp,
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        // icon card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    "Icon",
                    fontSize = 20.sp,
                    textAlign = TextAlign.Center
                )
                weatherData?.weather?.firstOrNull()?.icon?.let { iconCode ->
                    Image(
                        painter = painterResource(id = getWeatherIcon(iconCode)),
                        contentDescription = "Weather icon",
                        modifier = Modifier.size(100.dp)
                    )
                } ?: Text("---", fontSize = 24.sp)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = city,
            onValueChange = { city = it },
            label = { Text("City") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                scope.launch {
                    isLoading = true
                    try {
                        weatherData = RetrofitInstance.api.getCurrentWeather(
                            city = city,
                            apiKey = apiKey
                        )
                    } catch (e: Exception) {
                        // error
                    }
                    isLoading = false
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text(
                text = if (isLoading) "Loading..." else "Ok",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
