package com.example.farmify.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.farmify.R // Pastikan gambar ada di res/drawable

// --- Data Class untuk Forum ---
data class ForumArticle(
    val title: String,
    val description: String,
    val imageResId: Int
)

data class ForumCategory(
    val title: String,
    val articles: List<ForumArticle>
)

@Composable
fun ForumScreen(navController: NavController) {
    // --- Data Dummy Berdasarkan Gambar ---
    val forumCategories = listOf(
        ForumCategory(
            "Trending",
            listOf(
                ForumArticle(
                    "The Wonders of Urban Farming",
                    "Pelajari tentang keajaiban pertanian perkotaan dan bagaimana teknologi serta desain vertikal dapat mengubah cara kita bercocok tanam....",
                    R.drawable.forum_urban_farming
                ),
                ForumArticle(
                    "Vertical Gardening 101",
                    "Ingin menanam lebih banyak di ruang terbatas? Pelajari dasar-dasar taman vertikal untuk memaksimalkan hasil panen Anda.",
                    R.drawable.forum_vertical_garden
                )
            )
        ),
        ForumCategory(
            "Latest",
            listOf(
                ForumArticle(
                    "Sustainable Urban Agriculture",
                    "Ketahui cara bertani secara berkelanjutan di kawasan perkotaan. Dari penggunaan pupuk organik hingga teknik hidroponik, pelajari....",
                    R.drawable.forum_sustainable
                ),
                ForumArticle(
                    "Indoor Gardening Tips",
                    "Berbagi tips terbaik untuk merawat tanaman di dalam ruangan dengan baik dan benar.",
                    R.drawable.forum_indoor
                )
            )
        )
    )

    Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
        LazyColumn(modifier = Modifier.fillMaxSize()) {
            // Header dengan search dan filter
            item {
                ForumHeader()
            }

            // Daftar kategori artikel
            items(forumCategories) { category ->
                Column {
                    Text(
                        text = category.title,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(start = 16.dp, top = 24.dp, bottom = 8.dp)
                    )
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        items(category.articles) { article ->
                            ArticleCard(article = article)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ForumHeader() {
    var searchQuery by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf("All") }
    val filters = listOf("All", "New", "Trend", "Plant", "Trees")

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(bottomStart = 30.dp, bottomEnd = 30.dp))
            .background(Color(0xFFE8F5E9))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Spacer(modifier = Modifier.height(32.dp)) // Spacer untuk status bar
            // Search Bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Search") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search Icon") },
                shape = RoundedCornerShape(50),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color.Gray,
                    unfocusedBorderColor = Color.LightGray,
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White
                )
            )
            Spacer(modifier = Modifier.height(16.dp))

            // Filter Chips
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(filters) { filter ->
                    FilterChip(
                        text = filter,
                        isSelected = filter == selectedFilter,
                        onCLick = { selectedFilter = filter }
                    )
                }
            }
        }
    }
}

@Composable
fun FilterChip(text: String, isSelected: Boolean, onCLick: () -> Unit) {
    val backgroundColor = if (isSelected) Color(0xFF388E3C) else Color(0x99DCEADD)
    val contentColor = if (isSelected) Color.White else Color.DarkGray

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(backgroundColor)
            .clickable { onCLick() }
            .padding(horizontal = 20.dp, vertical = 10.dp)
    ) {
        Text(text = text, color = contentColor, fontWeight = FontWeight.Medium)
    }
}

@Composable
fun ArticleCard(article: ForumArticle) {
    Card(
        modifier = Modifier.width(250.dp),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column {
            Image(
                painter = painterResource(id = article.imageResId),
                contentDescription = article.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp),
                contentScale = ContentScale.Crop
            )
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = article.title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = article.description,
                    fontSize = 14.sp,
                    color = Color.Gray,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis,
                    lineHeight = 20.sp
                )
            }
        }
    }
}