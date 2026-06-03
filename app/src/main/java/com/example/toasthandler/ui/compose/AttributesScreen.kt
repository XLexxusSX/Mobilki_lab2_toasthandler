package com.example.toasthandler.ui.compose

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AttributesScreen(onBack: () -> Unit) {
    var text by remember { mutableStateOf("Sample Text") }
    var textColor by remember { mutableStateOf(Color.Black) }
    var textSize by remember { mutableStateOf(16.sp) }
    var backgroundColor by remember { mutableStateOf(Color.Transparent) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Attributes") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(8.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = text,
                onValueChange = { text = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .background(backgroundColor),
                textStyle = TextStyle(
                    color = textColor,
                    fontSize = textSize
                ),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = backgroundColor,
                    unfocusedContainerColor = backgroundColor
                )
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = { textColor = Color.Black },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("ЧЕРНЫЙ ТЕКСТ")
                }

                Button(
                    onClick = { textColor = Color.Red },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("КРАСНЫЙ ТЕКСТ")
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = { textSize = 8.sp },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("РАЗМЕР - 8SP")
                }

                Button(
                    onClick = { textSize = 24.sp },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("РАЗМЕР - 24SP")
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = { backgroundColor = Color.White },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("БЕЛЫЙ ФОН")
                }

                Button(
                    onClick = { backgroundColor = Color.Yellow },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("ЖЕЛТЫЙ ФОН")
                }
            }
        }
    }
}