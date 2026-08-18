package com.thomas.shopnova.ui.screens.intent

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.thomas.shopnova.ui.theme.ShopNovaTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun intentscreen(navController: NavController) {
    val mContext = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Customer Support") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    "How can we help you today?",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }

            item {
                SupportActionCard(
                    title = "Pay Via Mpesa",
                    subtitle = "Quick payment for your orders",
                    icon = Icons.Default.Payment,
                    onClick = {
                        val simToolKitLaunchIntent =
                            mContext.packageManager.getLaunchIntentForPackage("com.android.stk")
                        simToolKitLaunchIntent?.let { mContext.startActivity(it) }
                    }
                )
            }

            item {
                SupportActionCard(
                    title = "Live Chat",
                    subtitle = "Message our support team",
                    icon = Icons.Default.Chat,
                    onClick = {
                        val smsIntent = Intent(Intent.ACTION_SENDTO).apply {
                            data = Uri.parse("smsto:0726168478")
                            putExtra("sms_body", "Hello ShopNova Support, I need help with...")
                        }
                        mContext.startActivity(smsIntent)
                    }
                )
            }

            item {
                SupportActionCard(
                    title = "Call Support",
                    subtitle = "Available 24/7 for urgent issues",
                    icon = Icons.Default.Call,
                    onClick = {
                        val callIntent = Intent(Intent.ACTION_DIAL).apply {
                            data = Uri.parse("tel:0726168478")
                        }
                        mContext.startActivity(callIntent)
                    }
                )
            }

            item {
                SupportActionCard(
                    title = "Email Us",
                    subtitle = "Send us detailed feedback",
                    icon = Icons.Default.Email,
                    onClick = {
                        val emailIntent = Intent(Intent.ACTION_SEND).apply {
                            type = "message/rfc822"
                            putExtra(Intent.EXTRA_EMAIL, arrayOf("support@shopnova.com"))
                            putExtra(Intent.EXTRA_SUBJECT, "Customer Inquiry")
                        }
                        mContext.startActivity(Intent.createChooser(emailIntent, "Send Email"))
                    }
                )
            }

            item {
                SupportActionCard(
                    title = "Share App",
                    subtitle = "Tell your friends about ShopNova",
                    icon = Icons.Default.Share,
                    onClick = {
                        val shareIntent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_TEXT, "Hey, check out ShopNova for amazing deals!")
                        }
                        mContext.startActivity(Intent.createChooser(shareIntent, "Share"))
                    }
                )
            }
            
            item {
                SupportActionCard(
                    title = "Help Center",
                    subtitle = "Browse FAQs and guides",
                    icon = Icons.Default.Help,
                    onClick = {
                         // Could open a website
                    }
                )
            }
        }
    }
}

@Composable
fun SupportActionCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
    ) {
        ListItem(
            headlineContent = { Text(title, fontWeight = FontWeight.Bold) },
            supportingContent = { Text(subtitle) },
            leadingContent = {
                Surface(
                    color = MaterialTheme.colorScheme.primary,
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.size(40.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.onPrimary)
                    }
                }
            },
            trailingContent = {
                Icon(Icons.Default.ChevronRight, contentDescription = null)
            },
            colors = ListItemDefaults.colors(containerColor = androidx.compose.ui.graphics.Color.Transparent)
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun intentscreenPreview() {
    ShopNovaTheme {
        intentscreen(rememberNavController())
    }
}
