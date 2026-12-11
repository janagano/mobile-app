package com.example.studentmarketplace.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import com.example.studentmarketplace.R
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.studentmarketplace.navigation.Routes
import com.example.studentmarketplace.ui.*
import com.example.studentmarketplace.ui.theme.*

@Composable
fun SplashScreen(nav: NavController) {
    Column(
        Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.weight(1f))
        Image(painterResource(R.drawable.splash_art), null, Modifier.size(220.dp))
        Spacer(Modifier.height(16.dp))
        Text("Student Marketplace", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = TextDark)
        Text("سوق بين الطلبة", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = TextDark)
        Spacer(Modifier.height(12.dp))
        Text(
            "اشتري .. بيع .. وفر\nمستعمل .. و لسه مفيد",
            textAlign = TextAlign.Center, color = TextGray
        )
        Spacer(Modifier.weight(1f))
        PrimaryButton("ابدأ الآن") { nav.navigate(Routes.ONBOARDING) }
        Spacer(Modifier.height(12.dp))
        OutlineButton("تسجيل الدخول") { nav.navigate(Routes.LOGIN) }
        Spacer(Modifier.height(16.dp))
    }
}

private data class OnbPage(val image: Int, val title: String, val body: String)

@Composable
fun OnboardingScreen(nav: NavController) {
    val pages = listOf(
        OnbPage(R.drawable.onb1, "كتب وأدوات جامعية مستعملة",
            "ابحث عن الكتب والأدوات التي تحتاجها من زملائك الطلاب بأسعار مناسبة."),
        OnbPage(R.drawable.onb2, "إبحث وتصفح بسهولة",
            "استمتع بميزة البحث والتصفية للوصول إلى ما يناسبك بسرعة."),
        OnbPage(R.drawable.onb3, "تواصل مباشرة",
            "تواصل مع البائع أو المشتري بكل سهولة وأمان.")
    )
    var page by remember { mutableIntStateOf(0) }
    val last = page == pages.lastIndex

    Column(
        Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.weight(1f))
        Image(painterResource(pages[page].image), null, Modifier.size(260.dp))
        Spacer(Modifier.height(24.dp))
        Text(pages[page].title, fontSize = 22.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
        Spacer(Modifier.height(12.dp))
        Text(pages[page].body, color = TextGray, textAlign = TextAlign.Center)
        Spacer(Modifier.height(24.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            pages.indices.forEach { i ->
                Box(
                    Modifier.size(if (i == page) 10.dp else 8.dp).clip(CircleShape)
                        .background(if (i == page) Primary else Lavender)
                )
            }
        }
        Spacer(Modifier.weight(1f))
        PrimaryButton(if (last) "ابدأ الآن" else "التالي") {
            if (last) nav.navigate(Routes.LOGIN) { popUpTo(Routes.SPLASH) { inclusive = true } }
            else page++
        }
        if (!last) {
            TextButton(onClick = {
                nav.navigate(Routes.LOGIN) { popUpTo(Routes.SPLASH) { inclusive = true } }
            }) { Text("تخطي", color = Primary) }
        } else Spacer(Modifier.height(48.dp))
    }
}

@Composable
fun LoginScreen(nav: NavController) {
    val ctx = LocalContext.current
    var email by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }

    fun goHome() {
        nav.navigate(Routes.HOME) { popUpTo(nav.graph.id) { inclusive = true } }
    }

    Column(Modifier.fillMaxSize().padding(24.dp).verticalScroll(rememberScrollState())) {
        Spacer(Modifier.height(32.dp))
        Text("تسجيل الدخول", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(24.dp))
        AppField(email, { email = it }, "البريد الإلكتروني", "example@domain.com")
        Spacer(Modifier.height(16.dp))
        AppField(pass, { pass = it }, "كلمة المرور", "أدخل كلمة المرور", password = true)
        Spacer(Modifier.height(24.dp))
        PrimaryButton("تسجيل الدخول") {
            if (email.isBlank() || pass.isBlank())
                Toast.makeText(ctx, "من فضلك املأ كل البيانات", Toast.LENGTH_SHORT).show()
            else goHome()
        }
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("ليس لديك حساب؟", color = TextGray, fontSize = 13.sp)
            TextButton(onClick = {
                Toast.makeText(ctx, "إنشاء حساب جديد (قريباً)", Toast.LENGTH_SHORT).show()
            }) { Text("سجل الآن", color = Primary) }
        }
        Text("أو", color = TextGray, modifier = Modifier.align(Alignment.CenterHorizontally))
        Spacer(Modifier.height(12.dp))
        OutlineButton("متابعة بحساب Google") { goHome() }
        Spacer(Modifier.height(10.dp))
        OutlineButton("متابعة بحساب Apple") { goHome() }
    }
}