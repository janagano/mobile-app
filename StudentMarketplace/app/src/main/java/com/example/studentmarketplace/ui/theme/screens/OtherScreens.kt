package com.example.studentmarketplace.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale
import com.example.studentmarketplace.R
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.studentmarketplace.data.*
import com.example.studentmarketplace.navigation.Routes
import com.example.studentmarketplace.ui.*
import com.example.studentmarketplace.ui.theme.*

@Composable
fun ChatScreen(nav: NavController) {
    var text by remember { mutableStateOf("") }
    val listState = rememberLazyListState()
    val msgs = MarketRepo.messages

    LaunchedEffect(msgs.size) {
        if (msgs.isNotEmpty()) listState.animateScrollToItem(msgs.lastIndex)
    }

    Column(Modifier.fillMaxSize().imePadding()) {
        // الشريط العلوي
        Row(
            Modifier.fillMaxWidth().background(Color.White).padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { nav.popBackStack() }) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) }
            Avatar(R.drawable.avatar_ahmed, 40.dp)
            Spacer(Modifier.width(10.dp))
            Column {
                Text("Ahmed Mohamed", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Text("متصل", fontSize = 11.sp, color = GreenDark)
            }
        }
        // الرسائل
        LazyColumn(
            state = listState,
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(msgs) { m ->
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = if (m.mine) Arrangement.Start else Arrangement.End
                ) {
                    Column(
                        Modifier.clip(RoundedCornerShape(16.dp))
                            .background(if (m.mine) Lavender else Color.White)
                            .padding(horizontal = 14.dp, vertical = 8.dp)
                    ) {
                        if (m.imageRes != 0) {
                            Image(
                                painterResource(m.imageRes), null,
                                Modifier.size(150.dp, 115.dp).clip(RoundedCornerShape(12.dp)),
                                contentScale = ContentScale.Crop
                            )
                        } else Text(m.text, fontSize = 14.sp)
                        Text(m.time, fontSize = 10.sp, color = TextGray)
                    }
                }
            }
        }
        // صندوق الكتابة
        Row(
            Modifier.fillMaxWidth().background(Color.White).padding(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = text,
                onValueChange = { text = it },
                placeholder = { Text("اكتب رسالة...", color = TextGray) },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(24.dp),
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Primary, unfocusedBorderColor = Lavender
                )
            )
            Spacer(Modifier.width(8.dp))
            Box(
                Modifier.size(46.dp).clip(CircleShape).background(Primary).clickable {
                    if (text.isNotBlank()) {
                        MarketRepo.sendMessage(text.trim())
                        text = ""
                    }
                },
                contentAlignment = Alignment.Center
            ) { Icon(Icons.AutoMirrored.Filled.Send, null, tint = Color.White) }
        }
    }
}

private data class MenuItem(val icon: ImageVector, val label: String, val onClick: () -> Unit)

@Composable
fun ProfileScreen(nav: NavController) {
    val ctx = LocalContext.current
    val items = listOf(
        MenuItem(Icons.Default.Inventory2, "إعلاناتي") {
            MarketRepo.clearFilters(); nav.navigate(Routes.LIST)
        },
        MenuItem(Icons.Default.FavoriteBorder, "المفضلة") { nav.navigate(Routes.FAVORITES) },
        MenuItem(Icons.Default.ChatBubbleOutline, "المحادثات") { nav.navigate(Routes.CHAT) },
        MenuItem(Icons.Default.Flag, "الإبلاغ عن منتج") {
            Toast.makeText(ctx, "افتح المنتج واضغط على أيقونة العلم", Toast.LENGTH_SHORT).show()
        },
        MenuItem(Icons.Default.Settings, "الإعدادات") {
            Toast.makeText(ctx, "الإعدادات (قريباً)", Toast.LENGTH_SHORT).show()
        },
        MenuItem(Icons.AutoMirrored.Filled.Logout, "تسجيل الخروج") {
            nav.navigate(Routes.SPLASH) { popUpTo(nav.graph.id) { inclusive = true } }
        }
    )

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Avatar(R.drawable.avatar_mariam, 72.dp)
            Spacer(Modifier.width(14.dp))
            Column {
                Text("Mariam", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text("mariam@example.com", fontSize = 13.sp, color = TextGray)
            }
        }
        Spacer(Modifier.height(20.dp))
        Card(
            Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(2.dp)
        ) {
            items.forEach { item ->
                Row(
                    Modifier.fillMaxWidth().clickable(onClick = item.onClick).padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(item.icon, null, tint = Primary)
                    Spacer(Modifier.width(14.dp))
                    Text(item.label, modifier = Modifier.weight(1f))
                    Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, null, tint = TextGray)
                }
            }
        }
    }
}

@Composable
fun NotificationsScreen(nav: NavController) {
    Column(Modifier.fillMaxSize()) {
        ScreenHeader("الإشعارات") { nav.popBackStack() }
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(MarketRepo.notifications) { n ->
                val (icon, color) = when (n.type) {
                    0 -> Icons.Default.Warning to Red
                    1 -> Icons.Default.Email to Primary
                    2 -> Icons.Default.Favorite to Primary
                    else -> Icons.Default.CheckCircle to GreenDark
                }
                Card(
                    Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Row(Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                        Box(
                            Modifier.size(40.dp).clip(CircleShape).background(color.copy(alpha = 0.12f)),
                            contentAlignment = Alignment.Center
                        ) { Icon(icon, null, tint = color) }
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text(n.title, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                            Text(n.body, fontSize = 12.sp, color = TextGray)
                            Text(n.time, fontSize = 11.sp, color = TextGray)
                        }
                    }
                }
            }
        }
    }
}