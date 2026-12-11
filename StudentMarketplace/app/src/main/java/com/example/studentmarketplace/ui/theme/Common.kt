package com.example.studentmarketplace.ui

import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale
import com.example.studentmarketplace.R
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.studentmarketplace.data.*
import com.example.studentmarketplace.navigation.Routes
import com.example.studentmarketplace.ui.theme.*

@Composable
fun PrimaryButton(text: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = modifier.fillMaxWidth().height(50.dp),
        shape = RoundedCornerShape(14.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Primary)
    ) { Text(text, fontSize = 16.sp, fontWeight = FontWeight.Bold) }
}

@Composable
fun OutlineButton(text: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.fillMaxWidth().height(50.dp),
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, Primary)
    ) { Text(text, color = Primary, fontSize = 16.sp, fontWeight = FontWeight.Bold) }
}

fun categoryIcon(c: Category): ImageVector = when (c) {
    Category.BOOKS -> Icons.Default.Book
    Category.TOOLS -> Icons.Default.Calculate
    Category.ELECTRONICS -> Icons.Default.Laptop
    Category.OTHER -> Icons.Default.Category
}

// صورة المنتج (لو مفيش صورة بيعرض أيقونة الفئة)
@Composable
fun ProductImage(p: Product, modifier: Modifier = Modifier, iconSize: Dp = 36.dp, big: Boolean = false) {
    val res = if (big && p.bigImageRes != 0) p.bigImageRes else p.imageRes
    if (res != 0) {
        Image(painterResource(res), null, modifier, contentScale = ContentScale.Crop)
    } else {
        Box(modifier.background(Lavender), contentAlignment = Alignment.Center) {
            Icon(categoryIcon(p.category), null, tint = Primary, modifier = Modifier.size(iconSize))
        }
    }
}

@Composable
fun Avatar(res: Int, size: Dp) {
    Image(
        painterResource(res), null,
        Modifier.size(size).clip(CircleShape),
        contentScale = ContentScale.Crop
    )
}

@Composable
fun Tag(text: String, bg: Color, fg: Color) {
    Text(
        text, color = fg, fontSize = 12.sp,
        modifier = Modifier.clip(RoundedCornerShape(8.dp)).background(bg)
            .padding(horizontal = 10.dp, vertical = 4.dp)
    )
}

@Composable
fun RoundIcon(icon: ImageVector, tint: Color = TextDark, onClick: () -> Unit) {
    Box(
        Modifier.size(40.dp).clip(CircleShape).background(Color.White).clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) { Icon(icon, null, tint = tint, modifier = Modifier.size(22.dp)) }
}

@Composable
fun ScreenHeader(title: String, onBack: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) }
        Text(title, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = TextDark)
    }
}

@Composable
fun ProductCard(p: Product, onClick: () -> Unit) {
    Card(
        Modifier.fillMaxWidth().clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column {
            ProductImage(p, Modifier.fillMaxWidth().height(110.dp))
            Column(Modifier.padding(10.dp)) {
                Text(p.title, maxLines = 1, overflow = TextOverflow.Ellipsis, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                Text("EGP ${p.price}", color = Primary, fontWeight = FontWeight.Bold, fontSize = 13.sp)
            }
        }
    }
}

@Composable
fun ProductRow(p: Product, onClick: () -> Unit) {
    Card(
        Modifier.fillMaxWidth().clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
            ProductImage(p, Modifier.size(64.dp).clip(RoundedCornerShape(12.dp)))
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(p.title, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text("EGP ${p.price}", color = Primary, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                Text(p.university, color = TextGray, fontSize = 12.sp)
            }
            IconButton(onClick = { MarketRepo.toggleFavorite(p.id) }) {
                Icon(
                    if (p.favorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    null, tint = Red
                )
            }
        }
    }
}

@Composable
fun AppField(
    value: String,
    onChange: (String) -> Unit,
    label: String,
    placeholder: String,
    modifier: Modifier = Modifier,
    password: Boolean = false,
    number: Boolean = false,
    singleLine: Boolean = true,
    minLines: Int = 1
) {
    Column(modifier) {
        if (label.isNotEmpty())
            Text(label, fontWeight = FontWeight.Medium, fontSize = 14.sp, modifier = Modifier.padding(bottom = 6.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onChange,
            placeholder = { Text(placeholder, color = TextGray, fontSize = 14.sp) },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            singleLine = singleLine,
            minLines = minLines,
            visualTransformation = if (password) PasswordVisualTransformation() else VisualTransformation.None,
            keyboardOptions = KeyboardOptions(
                keyboardType = if (number) KeyboardType.Number else if (password) KeyboardType.Password else KeyboardType.Text
            ),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Primary,
                unfocusedBorderColor = Lavender,
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White
            )
        )
    }
}

@Composable
fun DropdownField(
    label: String,
    selected: String,
    options: List<String>,
    modifier: Modifier = Modifier,
    onSelect: (String) -> Unit
) {
    var open by remember { mutableStateOf(false) }
    Column(modifier) {
        Text(label, fontWeight = FontWeight.Medium, fontSize = 14.sp, modifier = Modifier.padding(bottom = 6.dp))
        Box {
            Row(
                Modifier.fillMaxWidth().height(56.dp)
                    .clip(RoundedCornerShape(12.dp)).background(Color.White)
                    .border(1.dp, Lavender, RoundedCornerShape(12.dp))
                    .clickable { open = true }.padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(if (selected.isEmpty()) "اختر" else selected, color = if (selected.isEmpty()) TextGray else TextDark)
                Icon(Icons.Default.KeyboardArrowDown, null, tint = TextGray)
            }
            DropdownMenu(expanded = open, onDismissRequest = { open = false }) {
                options.forEach {
                    DropdownMenuItem(text = { Text(it) }, onClick = { onSelect(it); open = false })
                }
            }
        }
    }
}

@Composable
fun BottomBar(nav: NavController) {
    val route = nav.currentBackStackEntryAsState().value?.destination?.route
    val items = listOf(
        Triple(Routes.HOME, "الرئيسية", Icons.Default.Home),
        Triple(Routes.FAVORITES, "المفضلة", Icons.Default.FavoriteBorder),
        Triple(Routes.ADD, "إضافة", Icons.Default.Add),
        Triple(Routes.CHAT, "المحادثات", Icons.Default.ChatBubbleOutline),
        Triple(Routes.PROFILE, "حسابي", Icons.Default.Person)
    )
    NavigationBar(containerColor = Color.White) {
        items.forEach { (r, label, icon) ->
            NavigationBarItem(
                selected = route == r,
                onClick = {
                    nav.navigate(r) {
                        popUpTo(Routes.HOME)
                        launchSingleTop = true
                    }
                },
                icon = {
                    if (r == Routes.ADD) {
                        Box(
                            Modifier.size(40.dp).clip(CircleShape).background(Primary),
                            contentAlignment = Alignment.Center
                        ) { Icon(icon, null, tint = Color.White) }
                    } else Icon(icon, null)
                },
                label = { Text(label, fontSize = 11.sp) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Primary,
                    selectedTextColor = Primary,
                    unselectedIconColor = TextGray,
                    unselectedTextColor = TextGray,
                    indicatorColor = Color.Transparent
                )
            )
        }
    }
}