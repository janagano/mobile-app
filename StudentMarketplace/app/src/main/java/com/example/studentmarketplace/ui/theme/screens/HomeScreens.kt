package com.example.studentmarketplace.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale
import com.example.studentmarketplace.R
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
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
import com.example.studentmarketplace.data.*
import com.example.studentmarketplace.navigation.Routes
import com.example.studentmarketplace.ui.*
import com.example.studentmarketplace.ui.theme.*

@Composable
fun HomeScreen(nav: NavController) {
    val cats = listOf(
        Triple("الكتب", Icons.Default.Book, Category.BOOKS),
        Triple("أدوات جامعية", Icons.Default.Calculate, Category.TOOLS),
        Triple("إلكترونيات", Icons.Default.Laptop, Category.ELECTRONICS),
        Triple("أخرى", Icons.Default.Category, Category.OTHER)
    )

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item(span = { GridItemSpan(maxLineSpan) }) {
            Column {
                // الترحيب + الجرس
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Avatar(R.drawable.avatar_mariam, 44.dp)
                    Spacer(Modifier.width(10.dp))
                    Column(Modifier.weight(1f)) {
                        Text("مرحباً،", fontSize = 12.sp, color = TextGray)
                        Text("Mariam", fontWeight = FontWeight.Bold)
                    }
                    RoundIcon(Icons.Default.Notifications) { nav.navigate(Routes.NOTIFICATIONS) }
                }
                Spacer(Modifier.height(16.dp))
                // مربع البحث
                Row(
                    Modifier.fillMaxWidth().height(50.dp).clip(RoundedCornerShape(14.dp))
                        .background(Color.White)
                        .clickable { MarketRepo.clearFilters(); nav.navigate(Routes.SEARCH) }
                        .padding(horizontal = 14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Search, null, tint = TextGray)
                    Spacer(Modifier.width(8.dp))
                    Text("ابحث عن كتاب، آلة، أو منتج...", color = TextGray, fontSize = 14.sp)
                }
                Spacer(Modifier.height(16.dp))
                // الفئات
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    cats.forEach { (label, icon, cat) ->
                        Column(
                            Modifier.clickable {
                                MarketRepo.clearFilters()
                                MarketRepo.filterCategory = cat
                                nav.navigate(Routes.LIST)
                            },
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Box(
                                Modifier.size(56.dp).clip(RoundedCornerShape(16.dp)).background(Lavender),
                                contentAlignment = Alignment.Center
                            ) { Icon(icon, null, tint = Primary) }
                            Spacer(Modifier.height(4.dp))
                            Text(label, fontSize = 12.sp)
                        }
                    }
                }
                Spacer(Modifier.height(16.dp))
                // البانر
                Box(
                    Modifier.fillMaxWidth().height(110.dp).clip(RoundedCornerShape(18.dp))
                        .background(Primary)
                ) {
                    Text(
                        "مستعمل اليوم\nمفيد بكرة", color = Color.White, fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.align(Alignment.CenterStart).padding(20.dp)
                    )
                    Image(
                        painterResource(R.drawable.banner_bag), null,
                        Modifier.align(Alignment.CenterEnd).fillMaxHeight().aspectRatio(1.1f),
                        contentScale = ContentScale.Crop
                    )
                }
                Spacer(Modifier.height(16.dp))
                Text("أحدث الإعلانات", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
        }
        items(MarketRepo.products, key = { it.id }) { p ->
            ProductCard(p) { nav.navigate(Routes.details(p.id)) }
        }
    }
}

@Composable
fun SearchScreen(nav: NavController) {
    var from by remember { mutableStateOf("") }
    var to by remember { mutableStateOf("") }
    val catOptions = listOf("الكل") + Category.values().map { it.label }

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { nav.popBackStack() }) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) }
            OutlinedTextField(
                value = MarketRepo.query,
                onValueChange = { MarketRepo.query = it },
                placeholder = { Text("ابحث...", color = TextGray) },
                leadingIcon = { Icon(Icons.Default.Search, null) },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.weight(1f),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Primary, unfocusedBorderColor = Lavender,
                    focusedContainerColor = Color.White, unfocusedContainerColor = Color.White
                )
            )
        }
        Spacer(Modifier.height(12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf<Pair<String, Category?>>("الكل" to null, "كتب" to Category.BOOKS, "أدوات جامعية" to Category.TOOLS)
                .forEach { (label, cat) ->
                    FilterChip(
                        selected = MarketRepo.filterCategory == cat,
                        onClick = { MarketRepo.filterCategory = cat },
                        label = { Text(label) }
                    )
                }
        }
        Spacer(Modifier.height(20.dp))
        Text("التصفية", fontWeight = FontWeight.Bold, fontSize = 18.sp)
        Spacer(Modifier.height(12.dp))
        DropdownField("الفئة", MarketRepo.filterCategory?.label ?: "الكل", catOptions) { chosen ->
            MarketRepo.filterCategory = Category.values().firstOrNull { it.label == chosen }
        }
        Spacer(Modifier.height(16.dp))
        Text("السعر", fontWeight = FontWeight.Medium, fontSize = 14.sp)
        Spacer(Modifier.height(6.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            AppField(from, { from = it }, "", "من", Modifier.weight(1f), number = true)
            AppField(to, { to = it }, "", "إلى", Modifier.weight(1f), number = true)
        }
        Spacer(Modifier.height(16.dp))
        Text("الحالة", fontWeight = FontWeight.Medium, fontSize = 14.sp)
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(MarketRepo.onlyNew, { MarketRepo.onlyNew = it })
            Text("جديد")
            Spacer(Modifier.width(24.dp))
            Checkbox(MarketRepo.onlyUsed, { MarketRepo.onlyUsed = it })
            Text("مستعمل")
        }
        Spacer(Modifier.height(24.dp))
        PrimaryButton("تطبيق") {
            MarketRepo.minPrice = from.toIntOrNull()
            MarketRepo.maxPrice = to.toIntOrNull()
            nav.navigate(Routes.LIST)
        }
    }
}

@Composable
fun ListScreen(nav: NavController) {
    val result = MarketRepo.filtered()
    Column(Modifier.fillMaxSize()) {
        Row(Modifier.padding(horizontal = 8.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { nav.popBackStack() }) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) }
            OutlinedTextField(
                value = MarketRepo.query,
                onValueChange = { MarketRepo.query = it },
                placeholder = { Text("ابحث...", color = TextGray) },
                leadingIcon = { Icon(Icons.Default.Search, null) },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.weight(1f),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Primary, unfocusedBorderColor = Lavender,
                    focusedContainerColor = Color.White, unfocusedContainerColor = Color.White
                )
            )
            IconButton(onClick = { nav.navigate(Routes.SEARCH) }) { Icon(Icons.Default.Tune, null, tint = Primary) }
        }
        if (result.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("لا توجد نتائج", color = TextGray)
            }
        } else {
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(result, key = { it.id }) { p ->
                    ProductRow(p) { nav.navigate(Routes.details(p.id)) }
                }
            }
        }
    }
}