package com.example.farmify.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

// Data class untuk menampung hasil rekomendasi
data class Recommendation(
    val area: String,
    val plants: String,
    val potCount: String,
    val medium: String,
    val lighting: String
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SpaceCalculatorScreen(navController: NavController) {
    // State untuk input pengguna
    var length by remember { mutableStateOf("") }
    var width by remember { mutableStateOf("") }
    var arrangement by remember { mutableStateOf("Vertikal") }

    // State untuk rekomendasi yang akan berubah secara dinamis
    val recommendation = generateRecommendation(length, width, arrangement)

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFFFF7F0) // Latar belakang krem
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            CalculatorHeader(navController)

            Card(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    // --- Input Luas Ruangan ---
                    SectionTitle("Luas Ruangan")
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        DimensionInput(
                            label = "Panjang",
                            value = length,
                            onValueChange = { length = it },
                            modifier = Modifier.weight(1f)
                        )
                        DimensionInput(
                            label = "Lebar",
                            value = width,
                            onValueChange = { width = it },
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // --- Input Jenis Penataan ---
                    SectionTitle("Jenis Penataan")
                    Spacer(modifier = Modifier.height(12.dp))
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf("Vertikal", "Horizontal", "Pot Gantung").forEach { item ->
                            SelectableChip(
                                text = item,
                                isSelected = item == arrangement,
                                onCLick = { arrangement = item }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))
                    Divider(color = Color.LightGray)
                    Spacer(modifier = Modifier.height(16.dp))

                    // --- Tampilan Rekomendasi ---
                    SectionTitle("Rekomendasi")
                    Spacer(modifier = Modifier.height(12.dp))
                    RecommendationDetails(recommendation = recommendation)
                }
            }
        }
    }
}

// Composable untuk header halaman
@Composable
fun CalculatorHeader(navController: NavController) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(bottomStart = 30.dp, bottomEnd = 30.dp))
            .background(Color(0xFFC8E6C9))
            .padding(horizontal = 16.dp, vertical = 20.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
            }
            Text(
                "Kalkulator Ruang",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 8.dp)
            )
        }
    }
}

// Composable untuk input dimensi
@Composable
fun DimensionInput(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier,
        label = { Text(label) },
        suffix = { Text("cm") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(8.dp)
    )
}

// Composable untuk judul setiap bagian
@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(Color(0xFF388E3C))
            .padding(horizontal = 16.dp, vertical = 8.dp),
        color = Color.White
    )
}


// Composable untuk menampilkan detail rekomendasi
@Composable
fun RecommendationDetails(recommendation: Recommendation) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            buildAnnotatedString {
                withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) { append("Ukuran: ") }
                append(recommendation.area)
            }
        )
        Text(
            buildAnnotatedString {
                withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) { append("Tanaman: ") }
                append(recommendation.plants)
            }
        )
        Text(
            buildAnnotatedString {
                withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) { append("Jumlah Pot: ") }
                append(recommendation.potCount)
            }
        )
        Text(
            buildAnnotatedString {
                withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) { append("Media Tanam: ") }
                append(recommendation.medium)
            }
        )
        Text(
            buildAnnotatedString {
                withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) { append("Pencahayaan: ") }
                append(recommendation.lighting)
            }
        )
    }
}


// Fungsi dummy untuk menghasilkan rekomendasi berdasarkan input
private fun generateRecommendation(length: String, width: String, arrangement: String): Recommendation {
    val p = length.toIntOrNull() ?: 0
    val l = width.toIntOrNull() ?: 0
    val areaCm = p * l
    val areaMeter = "${"%.1f".format(p / 100.0)} x ${"%.1f".format(l / 100.0)} meter"

    return when (arrangement) {
        "Vertikal" -> Recommendation(
            area = if (areaCm > 0) areaMeter else "1 x 2 meter",
            plants = "Sukulen, Kaktus, Pothos",
            potCount = "3-4 pot kecil",
            medium = "Tanah Kompos",
            lighting = "Cahaya Matahari Langsung"
        )
        "Horizontal" -> Recommendation(
            area = if (areaCm > 0) areaMeter else "2 x 3 meter",
            plants = "Selada, Bayam, Kangkung",
            potCount = "5-6 pot sedang",
            medium = "Hidroponik atau Tanah Gembur",
            lighting = "Cahaya Penuh / Sebagian"
        )
        "Pot Gantung" -> Recommendation(
            area = if (areaCm > 0) areaMeter else "Area Gantung",
            plants = "Sirih Gading, Pakis, Spider Plant",
            potCount = "2-3 pot gantung",
            medium = "Cocopeat & Sekam Bakar",
            lighting = "Cahaya Tidak Langsung"
        )
        else -> Recommendation("N/A", "N/A", "N/A", "N/A", "N/A")
    }
}