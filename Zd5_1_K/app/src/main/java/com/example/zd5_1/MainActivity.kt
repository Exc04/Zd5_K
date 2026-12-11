package com.example.zd5_1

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
import com.example.zd5_1.ui.navigation.NavGraph
import com.example.zd5_1.ui.theme.CollegeCatalogTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CollegeCatalogApp()
        }
    }
}

@Composable
fun CollegeCatalogApp() {
    // Поднятие состояния: тема хранится на верхнем уровне и переживает поворот экрана.
    var isDark by rememberSaveable { mutableStateOf(false) }

    CollegeCatalogTheme(darkTheme = isDark) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            NavGraph(
                isDark = isDark,
                onThemeChange = { isDark = !isDark }
            )
        }
    }
}
