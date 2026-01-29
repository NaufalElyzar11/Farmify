package com.example.farmify.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.farmify.R

// --- Data Class untuk Marketplace (Tidak Berubah) ---
data class MarketplaceItem(
    val name: String,
    val imageResId: Int,
    val detail: String,
    val price: String,
    val stock: Int
)

data class MarketplaceCategory(
    val name: String,
    val items: List<MarketplaceItem>
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MarketplaceScreen(navController: NavController) {
    // --- Data Dummy (Sama seperti sebelumnya) ---
    val categories = listOf(
        MarketplaceCategory(
            "Pupuk",
            listOf(
                MarketplaceItem("Pupuk ZA", R.drawable.pupuk_za, "50 Kg", "Rp 70.000", 10),
                MarketplaceItem("Pupuk Urea", R.drawable.pupuk_urea, "50 Kg", "Rp 90.000", 7),
                MarketplaceItem("Pupuk KCL", R.drawable.pupuk_kcl, "50 Kg", "Rp 85.000", 5)
            )
        ),
        MarketplaceCategory(
            "Alat Berkebun",
            listOf(
                MarketplaceItem("Sekop", R.drawable.alat_sekop, "1 pcs", "Rp 90.000", 2),
                MarketplaceItem("Gunting Kebun", R.drawable.alat_gunting, "1 pcs", "Rp 20.000", 15),
                MarketplaceItem("Pot Tanaman", R.drawable.alat_pot, "1 pcs", "Rp 15.000", 20)
            )
        )
    )

    Scaffold(
        // --- HEADER BARU: Menggunakan TopAppBar standar ---
        topBar = {
            TopAppBar(
                title = { Text("Marketplace", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFFFF7F0) // Warna disamakan dengan background
                )
            )
        },
        containerColor = Color(0xFFFFF7F0) // Latar belakang krem
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier.padding(paddingValues),
            contentPadding = PaddingValues(vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            categories.forEach { category ->
                item {
                    Text(
                        text = category.name,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(start = 16.dp)
                    )
                }
                item {
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        items(category.items) { item ->
                            MarketplaceItemCard(item = item)
                        }
                    }
                }
            }
        }
    }
}

// --- PERBAIKAN KARTU PRODUK ---
@Composable
fun MarketplaceItemCard(item: MarketplaceItem) {
    Card(
        modifier = Modifier.width(160.dp), // Sedikit diperlebar
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp), // Tinggi area gambar
                contentAlignment = Alignment.BottomCenter
            ) {
                Image(
                    painter = painterResource(id = item.imageResId),
                    contentDescription = item.name,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                // Banner nama produk (tanpa offset)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xCC388E3C)) // Diberi sedikit transparansi
                        .padding(vertical = 6.dp)
                ) {
                    Text(
                        text = item.name,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
            }
            // Detail produk
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(text = item.detail, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text(text = item.price, color = Color.Gray, fontSize = 14.sp)
                Text(text = "Stok: ${item.stock}", color = Color.Gray, fontSize = 14.sp)
            }
        }
    }
}