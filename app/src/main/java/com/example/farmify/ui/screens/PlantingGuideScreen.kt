package com.example.farmify.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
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
import com.example.farmify.navigation.AppRoutes

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PlantingGuideScreen(navController: NavController) {
    // State untuk kategori yang dipilih
    var selectedCategory by remember { mutableStateOf("Sayuran") }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFFFF7F0) // Latar belakang krem
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            GuideHeader(navController, "Panduan")

            Card(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    // --- Bagian Pilih Jenis ---
                    SectionTitle("Pilih jenis tanaman/ternak")
                    Spacer(modifier = Modifier.height(12.dp))
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        listOf("Sayuran", "Tanaman", "Ternak").forEach { item ->
                            SelectableChip(
                                text = item,
                                isSelected = item == selectedCategory,
                                onCLick = { selectedCategory = item }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))
                    Divider(color = Color.LightGray)
                    Spacer(modifier = Modifier.height(16.dp))

                    Text("Pilih opsi dari $selectedCategory:", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Spacer(modifier = Modifier.height(12.dp))

                    when (selectedCategory) {
                        "Sayuran" -> {
                            GuideOption(text = "Hidroponik", navController = navController)
                            Spacer(modifier = Modifier.height(12.dp))
                            GuideOption(text = "Akuaponik", navController = navController)
                        }
                        "Tanaman" -> {
                            GuideOption(text = "Tanaman Buah", navController = navController)
                            Spacer(modifier = Modifier.height(12.dp))
                            GuideOption(text = "Tanaman Hias", navController = navController)
                        }
                        "Ternak" -> {
                            GuideOption(text = "Ayam Petelur", navController = navController)
                            Spacer(modifier = Modifier.height(12.dp))
                            GuideOption(text = "Ikan Lele", navController = navController)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun GuideHeader(navController: NavController, title: String) {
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
            Text(title, fontSize = 22.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(start = 8.dp))
        }
    }
}

@Composable
fun GuideOption(text: String, navController: NavController) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                navController.navigate("${AppRoutes.GUIDE_DETAIL_BASE}/$text")
            },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9))
    ) {
        Text(
            text = text,
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            modifier = Modifier.padding(20.dp)
        )
    }
}