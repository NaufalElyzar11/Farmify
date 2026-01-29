package com.example.farmify.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun NutrientPlannerScreen(navController: NavController) {
    // Perubahan 1: Gunakan String untuk pilihan tunggal
    var selectedType by remember { mutableStateOf("Sayuran") }
    // Pilihan nutrisi tetap bisa lebih dari satu
    var selectedNutrients by remember { mutableStateOf(setOf("Pupuk Organik", "Vitamin A")) }

    val plantTypes = listOf("Sayuran", "Tanaman", "Ternak")
    val nutrientOptions = listOf("Vitamin A", "Pupuk Organik", "Pakan Ternak")

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFFFF7F0) // Warna latar belakang utama
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            NutrientPlannerHeader(navController)

            Card(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("Pilih jenis tanaman/ternak", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Spacer(modifier = Modifier.height(12.dp))
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        plantTypes.forEach { type ->
                            // Perubahan 2: Logika disederhanakan untuk pilihan tunggal
                            SelectableChip(
                                text = type,
                                isSelected = type == selectedType,
                                onCLick = { selectedType = type }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    Text("Nutrisi yang dibutuhkan", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Spacer(modifier = Modifier.height(12.dp))
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        nutrientOptions.forEach { nutrient ->
                            SelectableChip(
                                text = nutrient,
                                isSelected = nutrient in selectedNutrients,
                                onCLick = {
                                    selectedNutrients = if (nutrient in selectedNutrients) {
                                        selectedNutrients - nutrient
                                    } else {
                                        selectedNutrients + nutrient
                                    }
                                }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))
                    Divider(color = Color.LightGray)
                    Spacer(modifier = Modifier.height(16.dp))

                    Text("Rekomendasi", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    Spacer(modifier = Modifier.height(12.dp))
                    // Perubahan 3: Sesuaikan parameter fungsi rekomendasi
                    Text(
                        text = generateRecommendation(selectedType, selectedNutrients),
                        fontSize = 14.sp,
                        lineHeight = 22.sp,
                        color = Color.DarkGray
                    )
                }
            }
        }
    }
}

// Composable NutrientPlannerHeader dan SelectableChip tidak perlu diubah
@Composable
fun NutrientPlannerHeader(navController: NavController) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(bottomStart = 30.dp, bottomEnd = 30.dp))
            .background(Color(0xFFC8E6C9)) // Warna hijau muda
            .padding(horizontal = 16.dp, vertical = 20.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Kembali", tint = Color.Black)
            }
            Text(
                text = "Nutrient Planner",
                color = Color.Black,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 8.dp)
            )
        }
    }
}

@Composable
fun SelectableChip(
    text: String,
    isSelected: Boolean,
    onCLick: () -> Unit
) {
    val backgroundColor = if (isSelected) Color(0xFF388E3C) else Color.White
    val contentColor = if (isSelected) Color.White else Color.DarkGray
    val border = if (isSelected) null else Modifier.border(1.dp, Color.Gray, RoundedCornerShape(50))

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(backgroundColor)
            .then(border ?: Modifier)
            .clickable { onCLick() }
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(text = text, color = contentColor, fontWeight = FontWeight.SemiBold)
    }
}

// Perubahan 4: Sesuaikan parameter fungsi rekomendasi
private fun generateRecommendation(type: String, nutrients: Set<String>): String {
    if (nutrients.isEmpty()) {
        return "Pilih nutrisi yang dibutuhkan untuk melihat rekomendasi."
    }

    if (type == "Sayuran" && "Pupuk Organik" in nutrients) {
        return "• Pupuk Organik: Kompos + Pupuk NPK untuk merangsang pertumbuhan daun dan akar yang sehat.\n" +
                "• Frekuensi: Pemupukan setiap 7 hari untuk menjaga kesuburan tanah."
    }

    if (type == "Ternak" && "Pakan Ternak" in nutrients) {
        return "• Pakan Ternak: Berikan pakan konsentrat tinggi protein untuk mempercepat pertumbuhan.\n" +
                "• Jadwal: Pagi dan sore hari."
    }

    if (type == "Tanaman" && "Vitamin A" in nutrients) {
        return "• Vitamin: Vitamin A untuk memperkuat daun dan meningkatkan ketahanan tanaman terhadap penyakit."
    }

    return "Kombinasi yang Anda pilih akan menghasilkan rekomendasi terbaik. Pastikan nutrisi sesuai dengan jenis tanaman."
}