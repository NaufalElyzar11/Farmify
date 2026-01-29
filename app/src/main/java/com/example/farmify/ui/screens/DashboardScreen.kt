package com.example.farmify.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.automirrored.filled.HelpOutline
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.farmify.R
import com.example.farmify.navigation.AppRoutes
import kotlinx.coroutines.launch

data class FeatureItem(val name: String, val icon: Painter)

@Composable
fun DashboardScreen(navController: NavController) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    val features = listOf(
        FeatureItem("Planting Guide", painterResource(R.drawable.plant)),
        FeatureItem("Space Calculator", painterResource(R.drawable.kalkulator)),
        FeatureItem("Mini Garden Visualization", painterResource(R.drawable.mini_garden)),
        FeatureItem("Assistant", painterResource(R.drawable.assistant)),
        FeatureItem("Marketplace", painterResource(R.drawable.marketplace)),
        FeatureItem("Forum", painterResource(R.drawable.forum))
    )

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            AppDrawerContent(
                navController = navController,
                closeDrawer = { scope.launch { drawerState.close() } }
            )
        }
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color(0xFFFFF7F0)
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                DashboardHeader(onMenuClick = {
                    scope.launch { drawerState.open() }
                })
                Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                    Spacer(modifier = Modifier.height(20.dp))
                    WeatherCard(navController = navController)
                    Spacer(modifier = Modifier.height(20.dp))

                    // --- PERUBAHAN 1: Tambahkan modifier = Modifier.weight(1f) ---
                    FeatureGrid(
                        modifier = Modifier.weight(1f),
                        features = features,
                        navController = navController
                    )

                    // Spacer di bawah grid agar ada sedikit padding dari dasar layar
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}

// ... Composable AppDrawerContent, DashboardHeader, WeatherCard tidak berubah ...
// (Anda bisa biarkan kode yang sudah ada)

@Composable
fun AppDrawerContent(navController: NavController, closeDrawer: () -> Unit) {
    ModalDrawerSheet(
        drawerContainerColor = Color(0xFFDCEADD)
    ) {
        Column(
            modifier = Modifier
                .fillMaxHeight()
                .padding(16.dp)
        ) {
            NavigationDrawerItem(
                label = { Text("Dashboard") },
                selected = true,
                onClick = { closeDrawer() },
                icon = { Icon(Icons.Default.Dashboard, contentDescription = "Dashboard") },
                shape = RoundedCornerShape(50),
                colors = NavigationDrawerItemDefaults.colors(
                    selectedContainerColor = Color.White,
                    unselectedContainerColor = Color.Transparent,
                    selectedTextColor = Color.DarkGray,
                    selectedIconColor = Color.DarkGray
                )
            )
            Spacer(modifier = Modifier.height(8.dp))
            NavigationDrawerItem(
                label = { Text("Profile") },
                selected = false,
                onClick = { /* TODO: Navigasi ke Profile */ closeDrawer() },
                icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
                colors = NavigationDrawerItemDefaults.colors(unselectedContainerColor = Color.Transparent)
            )
            Spacer(modifier = Modifier.height(8.dp))
            NavigationDrawerItem(
                label = { Text("Setting") },
                selected = false,
                onClick = { /* TODO: Navigasi ke Setting */ closeDrawer() },
                icon = { Icon(Icons.Default.Settings, contentDescription = "Setting") },
                colors = NavigationDrawerItemDefaults.colors(unselectedContainerColor = Color.Transparent)
            )
            Spacer(modifier = Modifier.height(8.dp))
            NavigationDrawerItem(
                label = { Text("Assistant") },
                selected = false,
                onClick = {
                    navController.navigate(AppRoutes.AI_ASSISTANT_SCREEN)
                    closeDrawer()
                },
                icon = { Icon(Icons.Default.SupportAgent, contentDescription = "Assistant") },
                colors = NavigationDrawerItemDefaults.colors(unselectedContainerColor = Color.Transparent)
            )
            Spacer(modifier = Modifier.height(8.dp))
            NavigationDrawerItem(
                label = { Text("Help") },
                selected = false,
                onClick = { /* TODO: Navigasi ke Help */ closeDrawer() },
                icon = { Icon(Icons.AutoMirrored.Filled.HelpOutline, contentDescription = "Help") },
                colors = NavigationDrawerItemDefaults.colors(unselectedContainerColor = Color.Transparent)
            )

            Spacer(modifier = Modifier.weight(1f))

            OutlinedButton(
                onClick = {
                    closeDrawer()
                    navController.navigate(AppRoutes.LOGIN_SCREEN) {
                        popUpTo(navController.graph.startDestinationId) {
                            inclusive = true
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(50)
            ) {
                Text("LogOut")
                Spacer(modifier = Modifier.width(8.dp))
                Icon(Icons.AutoMirrored.Filled.ExitToApp, contentDescription = "Logout")
            }
        }
    }
}

@Composable
fun DashboardHeader(onMenuClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(bottomStart = 40.dp, bottomEnd = 40.dp))
            .background(Color(0xFFC8E6C9))
            .padding(top = 48.dp, bottom = 32.dp, start = 24.dp, end = 24.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onMenuClick) {
                Icon(
                    imageVector = Icons.Default.Menu,
                    contentDescription = "Menu",
                    tint = Color.Black
                )
            }
            Text(
                text = "DASHBOARD",
                color = Color.Black,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun WeatherCard(navController: NavController) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { navController.navigate(AppRoutes.WEATHER_SCREEN) },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier.padding(vertical = 12.dp, horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Cloud,
                contentDescription = "Weather Icon",
                modifier = Modifier.size(40.dp),
                tint = Color(0xFF4FC3F7)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = "Cuaca Hari Ini",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

// --- PERUBAHAN 2: Terima modifier sebagai parameter ---
@Composable
fun FeatureGrid(
    modifier: Modifier = Modifier,
    features: List<FeatureItem>,
    navController: NavController
) {
    LazyVerticalGrid(
        modifier = modifier, // Terapkan modifier di sini
        columns = GridCells.Fixed(2),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(features) { feature ->
            FeatureCard(feature = feature, onClick = {
                when (feature.name) {
                    "Mini Garden Visualization" -> { /* navController.navigate(AppRoutes.MINI_GARDEN_SCREEN) */ }
                    "Assistant" -> navController.navigate(AppRoutes.AI_ASSISTANT_SCREEN)
                    "Space Calculator" -> navController.navigate(AppRoutes.SPACE_CALCULATOR_SCREEN)
                    "Planting Guide" -> navController.navigate(AppRoutes.PLANTING_GUIDE_SCREEN)
                    "Forum" -> navController.navigate(AppRoutes.FORUM_SCREEN)
                    "Marketplace" -> navController.navigate(AppRoutes.MARKETPLACE_SCREEN)
                }
            })
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FeatureCard(feature: FeatureItem, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        modifier = Modifier.aspectRatio(1f),
        shape = RoundedCornerShape(24.dp),
        color = Color(0xFF8BC34A),
        shadowElevation = 4.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = feature.icon,
                contentDescription = feature.name,
                modifier = Modifier.size(50.dp)
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = feature.name,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = Color.White,
                textAlign = TextAlign.Center
            )
        }
    }
}