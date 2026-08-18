package com.thomas.shopnova.ui.screens.admin

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.thomas.shopnova.navigation.ROUTE_ADD_PRODUCT
import com.thomas.shopnova.navigation.ROUTE_HOME
import com.thomas.shopnova.navigation.ROUTE_VIEW_PRODUCTS
import com.thomas.shopnova.navigation.ROUTE_VIEW_ORDER
import com.thomas.shopnova.ui.theme.ShopNovaTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminDashboardScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Admin Dashboard", fontWeight = FontWeight.Bold) },
                actions = {
                    IconButton(onClick = { navController.navigate(ROUTE_HOME) }) {
                        Icon(Icons.Default.Logout, contentDescription = "Logout")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    actionIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Welcome, Admin",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(vertical = 24.dp)
            )

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                item {
                    AdminActionCard(
                        title = "Add Product",
                        icon = Icons.Default.AddBusiness,
                        color = Color(0xFF4CAF50),
                        onClick = { navController.navigate(ROUTE_ADD_PRODUCT) }
                    )
                }
                item {
                    AdminActionCard(
                        title = "Manage Products",
                        icon = Icons.Default.Inventory,
                        color = Color(0xFF2196F3),
                        onClick = { navController.navigate(ROUTE_VIEW_PRODUCTS) }
                    )
                }
                item {
                    AdminActionCard(
                        title = "View Orders",
                        icon = Icons.Default.ReceiptLong,
                        color = Color(0xFFFF9800),
                        onClick = { navController.navigate(ROUTE_VIEW_ORDER) }
                    )
                }
                item {
                    AdminActionCard(
                        title = "Settings",
                        icon = Icons.Default.Settings,
                        color = Color(0xFF9C27B0),
                        onClick = { /* Handle Settings */ }
                    )
                }
            }
        }
    }
}

@Composable
fun AdminActionCard(
    title: String,
    icon: ImageVector,
    color: Color,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(140.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = color,
                modifier = Modifier.size(48.dp)
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = title,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AdminDashboardScreenPreview() {
    ShopNovaTheme {
        AdminDashboardScreen(rememberNavController())
    }
}
