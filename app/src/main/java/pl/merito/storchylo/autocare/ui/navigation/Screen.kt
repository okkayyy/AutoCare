package pl.merito.storchylo.autocare.ui.navigation

// Definicja ekranów dostępnych w aplikacji.
sealed class Screen(val route: String) {

    data object Dashboard : Screen("dashboard")

    data object MyCar : Screen("my_car")

    data object Service : Screen("service")
}