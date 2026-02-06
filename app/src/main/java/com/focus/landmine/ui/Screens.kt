package com.focus.landmine.ui

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object UnitConverter : Screen("unit_converter")
    object AnaGonda : Screen("ana_gonda")
    object AreaMeasurement : Screen("area_measurement")
    object Khatian : Screen("khatian")
    object Settings : Screen("settings")
}
