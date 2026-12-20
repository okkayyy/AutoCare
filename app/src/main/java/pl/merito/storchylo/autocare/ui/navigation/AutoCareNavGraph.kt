package pl.merito.storchylo.autocare.ui.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import pl.merito.storchylo.autocare.data.container.AppContainer
import pl.merito.storchylo.autocare.ui.screens.DashboardScreen
import pl.merito.storchylo.autocare.ui.screens.MyCarScreen
import pl.merito.storchylo.autocare.ui.screens.ServiceScreen
import pl.merito.storchylo.autocare.ui.viewmodel.CarViewModel
import pl.merito.storchylo.autocare.ui.viewmodel.CarViewModelFactory

@Composable
fun AutoCareNavGraph(appContainer: AppContainer) {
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
                val carViewModel: CarViewModel = viewModel(
                    factory = CarViewModelFactory(appContainer.carDao)
                )

                MyCarScreen(carViewModel)
            }

            composable(Screen.Service.route) {
                ServiceScreen()
            }
        }
    }
}