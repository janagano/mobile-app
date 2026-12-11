package com.example.studentmarketplace.ui.screens

import com.example.studentmarketplace.R
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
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
fun DetailsScreen(nav: NavController, id: Int) {
    val p = MarketRepo.products.firstOrNull { it.id == id } ?: return

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        Box(Modifier.fillMaxWidth().height(280.dp)) {
            ProductImage(p, Modifier.fillMaxSize(), iconSize = 96.dp, big = true)
            Row(
                Modifier.fillMaxWidth().padding(12.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                RoundIcon(Icons.Default.ArrowForward) { nav.popBackStack() }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    RoundIcon(Icons.Default.Flag) { nav.navigate(Routes.report(p.id)) }
                    RoundIcon(
                        if (p.favorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        Red
                    ) { MarketRepo.toggleFavorite(p.id) }
                }
            }
        }
        Column(Modifier.padding(16.dp)) {
            Text(p.title, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(4.dp))
            Text("EGP ${p.price}", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Primary)
            Spacer(Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.LocationOn, null, tint = TextGray, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(4.dp))
                Text(p.university, color = TextGray, fontSize = 13.sp, modifier = Modifier.weight(1f))
                Text("منذ ${p.daysAgo} أيام", color = TextGray, fontSize = 13.sp)
            }
            Spacer(Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Tag(p.condition, GreenLight, GreenDark)
                Tag("حالة جيدة", GreenLight, GreenDark)
            }
            Spacer(Modifier.height(12.dp))
            Text(p.description, color = TextGray, fontSize = 14.sp)
            Spacer(Modifier.height(20.dp))
            PrimaryButton("تواصل مع البائع") { nav.navigate(Routes.CHAT) }
            Spacer(Modifier.height(12.dp))
            Card(
                Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Avatar(if (p.seller == "Sara Essam") R.drawable.avatar_sara else R.drawable.avatar_ahmed, 44.dp)
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text(p.seller, fontWeight = FontWeight.SemiBold)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Star, null, tint = Color(0xFFFFB400), modifier = Modifier.size(16.dp))
                            Text(" ${p.rating} (${p.reviews} تقييم)", fontSize = 12.sp, color = TextGray)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ReportScreen(nav: NavController, id: Int) {
    val ctx = LocalContext.current
    val p = MarketRepo.products.firstOrNull { it.id == id } ?: return
    val reasons = listOf("محتوى غير مناسب / مخالف", "منتج مزيف", "سعر غير منطقي", "تواصل خارج التطبيق", "أخرى")
    var selected by remember { mutableStateOf(reasons[0]) }
    var details by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        ScreenHeader("الإبلاغ عن منتج") { nav.popBackStack() }
        Column(Modifier.padding(16.dp)) {
            Card(
                Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Row(Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
                    ProductImage(p, Modifier.size(56.dp).clip(RoundedCornerShape(10.dp)))
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text(p.title, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                        Text("EGP ${p.price}", color = Primary, fontSize = 13.sp)
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
            Text("سبب الإبلاغ", fontWeight = FontWeight.Bold)
            reasons.forEach { r ->
                Row(
                    Modifier.fillMaxWidth().clickable { selected = r },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(selected = selected == r, onClick = { selected = r })
                    Text(r, fontSize = 14.sp)
                }
            }
            Spacer(Modifier.height(12.dp))
            AppField(
                details, { details = it }, "", "أضف تفاصيل إضافية (اختياري)",
                singleLine = false, minLines = 4
            )
            Spacer(Modifier.height(20.dp))
            PrimaryButton("إرسال البلاغ") {
                Toast.makeText(ctx, "تم إرسال البلاغ، شكراً لك", Toast.LENGTH_SHORT).show()
                nav.popBackStack()
            }
        }
    }
}

@Composable
fun AddScreen(nav: NavController) {
    val ctx = LocalContext.current
    var title by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("") }
    var condition by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        ScreenHeader("إضافة منتج جديد") { nav.popBackStack() }
        Column(Modifier.padding(16.dp)) {
            // مكان الصور (بديل مؤقت - الاختيار الحقيقي للصور في "الخطوات التالية")
            Box(
                Modifier.fillMaxWidth().height(110.dp).clip(RoundedCornerShape(14.dp))
                    .border(1.dp, Primary, RoundedCornerShape(14.dp))
                    .background(Color.White)
                    .clickable {
                        Toast.makeText(ctx, "رفع الصور هنضيفه في المرحلة الجاية", Toast.LENGTH_SHORT).show()
                    },
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Default.CameraAlt, null, tint = Primary)
                    Text("إضافة صور للمنتج (يمكنك حتى 5 صور)", color = TextGray, fontSize = 12.sp)
                }
            }
            Spacer(Modifier.height(16.dp))
            AppField(title, { title = it }, "اسم المنتج *", "مثال: كتاب Calculus")
            Spacer(Modifier.height(12.dp))
            DropdownField("الفئة *", category, Category.values().map { it.label }) { category = it }
            Spacer(Modifier.height(12.dp))
            AppField(price, { price = it }, "السعر (EGP) *", "أدخل السعر", number = true)
            Spacer(Modifier.height(12.dp))
            DropdownField("الحالة *", condition, listOf("جديد", "مستعمل")) { condition = it }
            Spacer(Modifier.height(24.dp))
            PrimaryButton("نشر المنتج") {
                val priceInt = price.toIntOrNull()
                val cat = Category.values().firstOrNull { it.label == category }
                if (title.isBlank() || priceInt == null || cat == null || condition.isEmpty()) {
                    Toast.makeText(ctx, "من فضلك املأ كل الحقول", Toast.LENGTH_SHORT).show()
                } else {
                    MarketRepo.addProduct(title, priceInt, cat, condition)
                    Toast.makeText(ctx, "تم نشر منتجك بنجاح", Toast.LENGTH_SHORT).show()
                    nav.navigate(Routes.HOME) { popUpTo(Routes.HOME) { inclusive = true } }
                }
            }
        }
    }
}

@Composable
fun FavoritesScreen(nav: NavController) {
    val favs = MarketRepo.products.filter { it.favorite }
    Column(Modifier.fillMaxSize()) {
        Text("المفضلة", fontSize = 20.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(16.dp))
        if (favs.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("لا توجد منتجات في المفضلة", color = TextGray)
            }
        } else {
            LazyColumn(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(favs, key = { it.id }) { p ->
                    ProductRow(p) { nav.navigate(Routes.details(p.id)) }
                }
            }
        }
    }
}