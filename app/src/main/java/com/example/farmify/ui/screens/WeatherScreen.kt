package com.example.farmify.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.Thermostat
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.farmify.ui.theme.FarmifyTheme

// Data class (tidak berubah)
data class WeatherDetailItem(
    val icon: ImageVector,
    val label: String,
    val value: String,
    val description: String? = null
)

data class DailyForecastItem(
    val icon: ImageVector,
    val temp: String,
    val day: String
)

@Composable
fun WeatherScreen(navController: NavController) {
    // Data dummy (tidak berubah)
    val weatherDetails = listOf(
        WeatherDetailItem(Icons.Default.WbSunny, "UV Index", "7", "Tinggi"),
        WeatherDetailItem(Icons.Default.Thermostat, "Kelembaban", "61%"),
        WeatherDetailItem(Icons.Default.WaterDrop, "Pengendapan", "4mm")
    )

    val forecasts = listOf(
        DailyForecastItem(Icons.Default.Cloud, "22°", "Jumat, 11 Juli"),
        DailyForecastItem(Icons.Default.WaterDrop, "19°", "Sabtu, 12 Juli"),
        DailyForecastItem(Icons.Default.WbSunny, "25°", "Minggu, 13 Juli"),
        DailyForecastItem(Icons.Default.WaterDrop, "20°", "Senin, 14 Juli")
    )

    FarmifyTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color(0xFFDCEADD)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .systemBarsPadding()
            ) {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                }
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(text = "Banjarmasin", fontSize = 24.sp, color = Color.DarkGray)
                    Text("30°C", fontSize = 100.sp, fontWeight = FontWeight.Bold, color = Color(0xFF333333))
                    Text("Cerah", fontSize = 22.sp, color = Color.DarkGray)
                    Spacer(modifier = Modifier.height(32.dp))
                    WeatherDetailsCard(details = weatherDetails)
                    Spacer(modifier = Modifier.height(32.dp))
                    ForecastSection(forecasts = forecasts)
                }
            }
        }
    }
}

// --- PERBAIKAN FINAL DI SINI ---
@Composable
fun WeatherDetailsCard(details: List<WeatherDetailItem>) {
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        // Struktur diubah menjadi Column yang berisi beberapa Row
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp) // Jarak antar baris
        ) {
            // Baris 1: Ikon
            Row {
                details.forEach { detail ->
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.weight(1f)) {
                        Icon(detail.icon, contentDescription = detail.label, tint = Color.Gray)
                    }
                }
            }

            // Baris 2: Label
            Row {
                details.forEach { detail ->
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.weight(1f)) {
                        Text(text = detail.label, fontSize = 14.sp, color = Color.Gray, textAlign = TextAlign.Center)
                    }
                }
            }

            // Baris 3: Nilai (Value)
            Row {
                details.forEach { detail ->
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.weight(1f)) {
                        Text(text = detail.value, fontSize = 20.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                    }
                }
            }

            // Baris 4: Deskripsi (Tinggi, dll.)
            Row {
                details.forEach { detail ->
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.weight(1f)) {
                        Text(text = detail.description ?: "", fontSize = 14.sp, color = Color.Gray, textAlign = TextAlign.Center)
                    }
                }
            }
        }
    }
}

// Composable lain tidak berubah
@Composable
fun ForecastSection(forecasts: List<DailyForecastItem>) {
    Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.Start) {
        Text("Next days", fontSize = 18.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(start = 8.dp, bottom = 12.dp))
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            forecasts.forEach { forecast ->
                ForecastItem(item = forecast)
            }
        }
    }
}

@Composable
fun ForecastItem(item: DailyForecastItem) {
    Card(
        shape = RoundedCornerShape(50),
        colors = CardDefaults.cardColors(containerColor = Color(0x99FFFFFF)),
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Row(modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(item.icon, contentDescription = null, modifier = Modifier.size(32.dp), tint = Color.DarkGray)
            Spacer(modifier = Modifier.width(16.dp))
            Text(item.day, modifier = Modifier.weight(1f), fontSize = 16.sp, color = Color.DarkGray)
            Text(item.temp, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color.DarkGray)
        }
    }
}