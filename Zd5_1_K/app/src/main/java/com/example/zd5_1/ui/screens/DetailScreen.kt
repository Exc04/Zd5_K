package com.example.zd5_1.ui.screens

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.content.res.Configuration
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.zd5_1.data.Specialty
import com.example.zd5_1.data.SpecialtyRepository
import com.example.zd5_1.ui.theme.CollegeCatalogTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    specialty: Specialty?,
    onBack: () -> Unit
) {
    Scaffold(
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            TopAppBar(
                title = { Text("Специальность") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Назад"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { innerPadding ->
        if (specialty == null) {
            Text(
                text = "Специальность не найдена",
                modifier = Modifier
                    .padding(innerPadding)
                    .padding(16.dp)
            )
            return@Scaffold
        }

        val context = LocalContext.current

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            Text(
                text = specialty.name,
                style = MaterialTheme.typography.headlineSmall
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Код: ${specialty.code}",
                color = MaterialTheme.colorScheme.primary
            )
            Text(text = "Срок обучения: ${specialty.duration}")
            Text(text = "Квалификация: ${specialty.qualification}")

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = specialty.description,
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = { openDialer(context, "tel:+73430000000") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RectangleShape
            ) {
                Text("Позвонить в приёмную комиссию")
            }
        }
    }
}

private fun openDialer(context: Context, phone: String) {
    val intent = Intent(Intent.ACTION_DIAL, Uri.parse(phone))
    try {
        context.startActivity(intent)
    } catch (exception: ActivityNotFoundException) {
        Toast.makeText(context, "Не найдено приложение «Телефон»", Toast.LENGTH_SHORT).show()
    }
}

@Preview(showBackground = true, name = "Специальность — светлая тема")
@Composable
private fun DetailScreenPreview() {
    CollegeCatalogTheme(darkTheme = false) {
        DetailScreen(
            specialty = SpecialtyRepository.getById(1),
            onBack = {}
        )
    }
}

@Preview(
    showBackground = true,
    name = "Специальность — тёмная тема",
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
private fun DetailScreenDarkPreview() {
    CollegeCatalogTheme(darkTheme = true) {
        DetailScreen(
            specialty = SpecialtyRepository.getById(1),
            onBack = {}
        )
    }
}
