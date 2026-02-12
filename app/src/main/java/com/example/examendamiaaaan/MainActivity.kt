package com.example.examendamiaaaan

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.examendamiaaaan.ui.screens.ProductScreen
import com.example.examendamiaaaan.ui.theme.ExamendamiaaanTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ExamendamiaaanTheme {
                ProductScreen()
            }
        }
    }
}
