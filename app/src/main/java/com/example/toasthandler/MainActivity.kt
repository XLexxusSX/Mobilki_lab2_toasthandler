package com.example.toasthandler

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.toasthandler.ui.compose.ToastHandlerApp
import com.example.toasthandler.ui.compose.ToastHandlerTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            ToastHandlerTheme {
                ToastHandlerApp()
            }
        }
    }
}