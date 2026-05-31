package com.example.aiassis.navigation

import androidx.compose.runtime.Composable

import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.aiassis.uis.screens.SplashScreen
import com.example.aiassistant.ui.screens.ChatScreen


@Composable
fun Nav(){

    val navController = rememberNavController()
    NavHost(navController = navController,
        startDestination = "splash"
    ){
        composable("splash") {
            SplashScreen(navController)
        }
        composable("chat") {
            ChatScreen()
        }
    }
}