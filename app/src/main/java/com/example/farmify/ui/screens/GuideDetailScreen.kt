package com.example.farmify.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

// Data class untuk menampung isi panduan
data class GuideDetail(
    val title: String,
    val description: String,
    val steps: List<String>,
    val tips: List<String>
)

@Composable
fun GuideDetailScreen(navController: NavController, topic: String?) {
    val guide = getGuideDetails(topic ?: "Tidak Ditemukan")

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFFFF7F0) // Latar belakang krem
    ) {
        Column {
            GuideHeader(navController, guide.title)

            LazyColumn(contentPadding = PaddingValues(16.dp)) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White)
                    ) {
                        Column(modifier = Modifier.padding(20.dp)) {
                            Text(guide.description, lineHeight = 24.sp)

                            Spacer(modifier = Modifier.height(24.dp))

                            Text("Langkah-langkah:", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            Spacer(modifier = Modifier.height(8.dp))
                            guide.steps.forEachIndexed { index, step ->
                                Text(" ${index + 1}. $step", lineHeight = 22.sp)
                            }

                            Spacer(modifier = Modifier.height(24.dp))

                            Text("Tips Perawatan:", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            Spacer(modifier = Modifier.height(8.dp))
                            guide.tips.forEach { tip ->
                                Text("• $tip", lineHeight = 22.sp)
                            }
                        }
                    }
                }
            }
        }
    }
}

// Fungsi dummy untuk menyediakan konten panduan
private fun getGuideDetails(topic: String): GuideDetail {
    return when (topic) {
        "Hidroponik" -> GuideDetail(
            title = "Panduan Hidroponik",
            description = "Hidroponik adalah metode menanam tanpa menggunakan tanah. Nutrisi yang dibutuhkan tanaman diberikan melalui larutan air.",
            steps = listOf(
                "Siapkan wadah, net pot, dan media tanam (rockwool).",
                "Semai benih pada rockwool yang sudah dibasahi.",
                "Buat larutan nutrisi AB Mix sesuai petunjuk.",
                "Pindahkan semaian ke net pot dan letakkan di sistem hidroponik.",
                "Pastikan akar tanaman menyentuh larutan nutrisi."
            ),
            tips = listOf(
                "Jaga pH air antara 5.5 - 6.5.",
                "Periksa kadar nutrisi secara berkala.",
                "Pastikan tanaman mendapat cukup sinar matahari (minimal 6 jam)."
            )
        )
        "Akuaponik" -> GuideDetail(
            title = "Panduan Akuaponik",
            description = "Akuaponik adalah sistem simbiosis antara akuakultur (budidaya ikan) dan hidroponik (budidaya tanaman tanpa tanah).",
            steps = listOf(
                "Siapkan kolam ikan dan media tanam di atasnya.",
                "Isi kolam dengan air dan masukkan ikan (contoh: lele, nila).",
                "Gunakan pompa untuk mengalirkan air dari kolam ikan ke media tanam.",
                "Tanam sayuran di media tanam.",
                "Air kotor dari ikan akan menjadi pupuk alami untuk tanaman."
            ),
            tips = listOf(
                "Pilih ikan dan tanaman yang memiliki kebutuhan suhu serupa.",
                "Beri pakan ikan secara teratur.",
                "Monitor kualitas air untuk kesehatan ikan dan tanaman."
            )
        )
        else -> GuideDetail(
            title = "Panduan Tidak Ditemukan",
            description = "Konten untuk topik ini belum tersedia.",
            steps = emptyList(),
            tips = emptyList()
        )
    }
}