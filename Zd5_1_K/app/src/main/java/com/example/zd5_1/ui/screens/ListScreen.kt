package com.example.zd5_1.ui.screens

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.zd5_1.data.Specialty
import com.example.zd5_1.data.SpecialtyRepository
import com.example.zd5_1.ui.theme.CollegeCatalogTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen(
    specialties: List<Specialty>,
    isDark: Boolean,
    onThemeChange: () -> Unit,
    onSpecialtyClick: (Specialty) -> Unit
) {
    Scaffold(
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            TopAppBar(
                title = { Text("Каталог ИТ-специальностей") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        bottomBar = {
            BottomAppBar(
                containerColor = MaterialTheme.colorScheme.surface
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Тема")
                    Button(
                        onClick = onThemeChange,
                        shape = RectangleShape
                    ) {
                        Text(if (isDark) "Светлая" else "Тёмная")
                    }
                }
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(items = specialties, key = { it.id }) { specialty ->
                Card(
                    onClick = { onSpecialtyClick(specialty) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = specialty.name,
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = "Код ${specialty.code} · ${specialty.duration}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, name = "Каталог — светлая тема")
@Composable
private fun ListScreenPreview() {
    CollegeCatalogTheme(darkTheme = false) {
        ListScreen(
            specialties = SpecialtyRepository.getAll(),
            isDark = false,
            onThemeChange = {},
            onSpecialtyClick = {}
        )
    }
}

@Preview(
    showBackground = true,
    name = "Каталог — тёмная тема",
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
private fun ListScreenDarkPreview() {
    CollegeCatalogTheme(darkTheme = true) {
        ListScreen(
            specialties = SpecialtyRepository.getAll(),
            isDark = true,
            onThemeChange = {},
            onSpecialtyClick = {}
        )
    }
}
