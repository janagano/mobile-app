package com.example.studentmarketplace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.studentmarketplace.navigation.AppNav
import com.example.studentmarketplace.ui.theme.StudentMarketplaceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StudentMarketplaceTheme {
                AppNav()
            }
        }
    }
}