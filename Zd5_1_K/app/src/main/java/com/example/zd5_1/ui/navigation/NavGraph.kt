package com.example.zd5_1.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.zd5_1.data.SpecialtyRepository
import com.example.zd5_1.ui.screens.DetailScreen
import com.example.zd5_1.ui.screens.ListScreen

@Composable
fun NavGraph(
    isDark: Boolean,
    onThemeChange: () -> Unit,
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = "list"
    ) {
        composable("list") {
            ListScreen(
                specialties = SpecialtyRepository.getAll(),
                isDark = isDark,
                onThemeChange = onThemeChange,
                onSpecialtyClick = { specialty ->
                    navController.navigate("detail/${specialty.id}")
                }
            )
        }

        composable(
            route = "detail/{specialtyId}",
            arguments = listOf(navArgument("specialtyId") { type = NavType.IntType })
        ) { entry ->
            val specialtyId = entry.arguments?.getInt("specialtyId") ?: -1
            DetailScreen(
                specialty = SpecialtyRepository.getById(specialtyId),
                onBack = { navController.popBackStack() }
            )
        }
    }
}
