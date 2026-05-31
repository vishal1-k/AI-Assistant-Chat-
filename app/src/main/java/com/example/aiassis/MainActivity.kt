package com.example.aiassis

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.aiassis.navigation.Nav

import com.example.aiassis.ui.theme.AiAssisTheme
import com.example.aiassis.uis.screens.SplashScreen
import com.example.aiassistant.ui.screens.ChatScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {


        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AiAssisTheme {
                Scaffold{ innerPadding ->

                    Box(
                        modifier = Modifier.padding(innerPadding)
                    ){
                        Nav()
                    }

                }
            }
        }
    }
}


