package com.example.studentmarketplace.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.studentmarketplace.ui.BottomBar
import com.example.studentmarketplace.ui.screens.*
import com.example.studentmarketplace.ui.theme.Bg

object Routes {
    const val SPLASH = "splash"
    const val ONBOARDING = "onboarding"
    const val LOGIN = "login"
    const val HOME = "home"
    const val SEARCH = "search"
    const val LIST = "list"
    const val DETAILS = "details/{id}"
    const val CHAT = "chat"
    const val ADD = "add"
    const val FAVORITES = "favorites"
    const val PROFILE = "profile"
    const val REPORT = "report/{id}"
    const val NOTIFICATIONS = "notifications"

    fun details(id: Int) = "details/$id"
    fun report(id: Int) = "report/$id"
}

@Composable
fun AppNav() {
    val nav = rememberNavController()
    val route = nav.currentBackStackEntryAsState().value?.destination?.route
    val showBar = route in listOf(Routes.HOME, Routes.FAVORITES, Routes.ADD, Routes.CHAT, Routes.PROFILE)

    Scaffold(
        containerColor = Bg,
        bottomBar = { if (showBar) BottomBar(nav) }
    ) { pad ->
        NavHost(nav, startDestination = Routes.SPLASH, modifier = Modifier.padding(pad)) {
            composable(Routes.SPLASH) { SplashScreen(nav) }
            composable(Routes.ONBOARDING) { OnboardingScreen(nav) }
            composable(Routes.LOGIN) { LoginScreen(nav) }
            composable(Routes.HOME) { HomeScreen(nav) }
            composable(Routes.SEARCH) { SearchScreen(nav) }
            composable(Routes.LIST) { ListScreen(nav) }
            composable(
                Routes.DETAILS,
                arguments = listOf(navArgument("id") { type = NavType.IntType })
            ) { DetailsScreen(nav, it.arguments?.getInt("id") ?: 0) }
            composable(
                Routes.REPORT,
                arguments = listOf(navArgument("id") { type = NavType.IntType })
            ) { ReportScreen(nav, it.arguments?.getInt("id") ?: 0) }
            composable(Routes.ADD) { AddScreen(nav) }
            composable(Routes.FAVORITES) { FavoritesScreen(nav) }
            composable(Routes.CHAT) { ChatScreen(nav) }
            composable(Routes.PROFILE) { ProfileScreen(nav) }
            composable(Routes.NOTIFICATIONS) { NotificationsScreen(nav) }
        }
    }
}