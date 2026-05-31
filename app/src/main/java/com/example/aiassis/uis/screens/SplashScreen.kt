package com.example.aiassis.uis.screens

import android.window.SplashScreen
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.aiassis.R
import kotlinx.coroutines.delay


@Composable
fun SplashScreen(navController : NavController){

   LaunchedEffect(Unit) {
        delay(2000)
        navController.navigate("Chat"){
            popUpTo("splash"){
                inclusive = true
            }

        }
    }

    Box(
        modifier = Modifier.fillMaxSize(),

    ){

        Image(
            painter = painterResource(R.drawable.splashscreen),
            contentDescription = "Background Img",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )


        Box(modifier = Modifier.fillMaxSize()
            .padding(bottom = 50.dp),
            contentAlignment = Alignment.BottomCenter){
            Text(text = "Loading...", fontSize = 25.sp,
                color = Color.White,
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.SemiBold
            )

        }








    }

}

