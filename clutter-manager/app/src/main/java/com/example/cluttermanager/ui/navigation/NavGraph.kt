package com.example.cluttermanager.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.cluttermanager.ui.screens.home.HomeScreen
import com.example.cluttermanager.ui.screens.inventory.InventoryScreen
import com.example.cluttermanager.ui.screens.add.AddItemScreen
import com.example.cluttermanager.ui.screens.scan.ScanItemScreen
import com.example.cluttermanager.ui.screens.history.HistoryScreen
import com.example.cluttermanager.ui.screens.settings.SettingsScreen

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Inventory : Screen("inventory")
    object AddItem : Screen("add_item")
    object ScanItem : Screen("scan_item")
    object History : Screen("history")
    object Settings : Screen("settings")
}

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(navController)
        }
        composable(Screen.Inventory.route) {
            InventoryScreen(navController)
        }
        composable(Screen.AddItem.route) {
            AddItemScreen(navController)
        }
        composable(Screen.ScanItem.route) {
            ScanItemScreen(navController)
        }
        composable(Screen.History.route) {
            HistoryScreen(navController)
        }
        composable(Screen.Settings.route) {
            SettingsScreen(navController)
        }
    }
}
