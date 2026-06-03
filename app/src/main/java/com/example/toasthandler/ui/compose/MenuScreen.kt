package com.example.toasthandler.ui.compose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuScreen(
    onToastClick: () -> Unit,
    onLoggingClick: () -> Unit,
    onAttributesClick: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("ToastHandler") }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                onClick = onToastClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Уведомление Toast")
            }

            Button(
                onClick = onLoggingClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Логирование")
            }

            Button(
                onClick = onAttributesClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Атрибуты")
            }
        }
    }
}