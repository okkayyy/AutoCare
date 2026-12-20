package pl.merito.storchylo.autocare.ui.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import pl.merito.storchylo.autocare.ui.screens.DashboardScreen

@Composable
fun AutoCareNavGraph() {

    val navController = rememberNavController()

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar {

                NavigationBarItem(
                    selected = currentRoute == Screen.Dashboard.route,
                    onClick = {
                        navController.navigate(Screen.Dashboard.route) {
                            popUpTo(Screen.Dashboard.route) {
                                inclusive = false
                            }
                            launchSingleTop = true
                        }
                    },
                    icon = {},
                    label = { Text("Start") }
                )

                NavigationBarItem(
                    selected = currentRoute == Screen.MyCar.route,
                    onClick = {
                        navController.navigate(Screen.MyCar.route) {
                            launchSingleTop = true
                        }
                    },
                    icon = {},
                    label = { Text("Samochód") }
                )

                NavigationBarItem(
                    selected = currentRoute == Screen.Service.route,
                    onClick = {
                        navController.navigate(Screen.Service.route) {
                            launchSingleTop = true
                        }
                    },
                    icon = {},
                    label = { Text("Serwis") }
                )
            }
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = Screen.Dashboard.route,
            modifier = Modifier.padding(innerPadding)
        ) {

            composable(Screen.Dashboard.route) {
                DashboardScreen()
            }

            composable(Screen.MyCar.route) {
                PlaceholderScreen(
                    title = "Mój samochód",
                    description = "Tutaj znajdziesz dane swojego pojazdu."
                )
            }

            composable(Screen.Service.route) {
                PlaceholderScreen(
                    title = "Historia serwisowa",
                    description = "Tutaj znajdziesz historię napraw i przeglądów."
                )
            }
        }
    }
}

@Composable
private fun PlaceholderScreen(
    title: String,
    description: String
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(24.dp)
        ) {
            Text(title)
            Text(description)
        }
    }
}