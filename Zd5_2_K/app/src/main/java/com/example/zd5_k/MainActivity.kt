package com.example.zd5_k

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.zd5_k.data.MarketplaceRepository
import com.example.zd5_k.ui.screens.DetailScreen
import com.example.zd5_k.ui.screens.ListScreen
import com.example.zd5_k.ui.theme.MarketplaceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MarketplaceApp()
        }
    }
}

@Composable
fun MarketplaceApp() {
    // Состояние темы поднято на верхний уровень и сохраняется через rememberSaveable.
    var isDark by rememberSaveable { mutableStateOf(false) }

    MarketplaceTheme(darkTheme = isDark) {
        Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
            val navController = rememberNavController()

            NavHost(navController = navController, startDestination = "catalog") {
                composable("catalog") {
                    ListScreen(
                        products = MarketplaceRepository.getAll(),
                        isDark = isDark,
                        onToggleTheme = { isDark = !isDark },
                        onProductClick = { product ->
                            navController.navigate("product/${product.id}")
                        }
                    )
                }

                composable(
                    route = "product/{productId}",
                    arguments = listOf(navArgument("productId") { type = NavType.IntType })
                ) { entry ->
                    val productId = entry.arguments?.getInt("productId") ?: -1
                    DetailScreen(
                        product = MarketplaceRepository.getById(productId),
                        onBack = { navController.popBackStack() }
                    )
                }
            }
        }
    }
}
