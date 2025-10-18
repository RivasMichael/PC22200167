package com.example.pc22200167.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.pc22200167.presentation.components.CurrencyConverter
import com.example.pc22200167.presentation.components.DogAgeScreen
import com.example.pc22200167.presentation.components.TechCatalog
import com.example.pc22200167.presentation.home.HomeScreen

@Composable
fun AppNavigation(navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(
        navController = navController,
        startDestination = "home",
        modifier = modifier
    ) {
        composable("home") {
            HomeScreen(
                onDogAgeCalculatorClick = { navController.navigate("dog_age") },
                onCurrencyConverterClick = { navController.navigate("currency") },
                onTechProductCatalogClick = { navController.navigate("catalog") }
            )
        }

        composable("dog_age") { DogAgeScreen(onBackClick = { navController.popBackStack() }) }
        composable("currency") { CurrencyConverter(onBackClick = { navController.popBackStack() }) }
        composable("catalog") { TechCatalog(onBackClick = { navController.popBackStack() }) }
    }
}
