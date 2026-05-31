package com.example.aiassis.uis.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.Placeholder
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.dp
import com.example.aiassis.R

@Composable
fun MessageInput(
    onSend: (String) -> Unit
) {

    var text by remember {
        mutableStateOf("")
    }

    Row(
        modifier = Modifier.padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        OutlinedTextField(
            modifier = Modifier.weight(1f),
            value = text,
            onValueChange = {
                text = it
            },
            placeholder = {
                Text(text = "Type Your Message....")

            }
        )

        Box(
            modifier = Modifier
                .padding(start = 8.dp)
                .size(60.dp)
                .clip(RoundedCornerShape(30.dp))
                .background(color = colorResource(R.color.Light_Blue)),
            contentAlignment = Alignment.Center
        ){

            IconButton(
                onClick = {

                    if(text.isNotEmpty()){
                        onSend(text)
                        text = ""
                    }
                }

            ) {
                Icon(
                    imageVector = Icons.Default.Send,
                    contentDescription = "send",
                    tint = Color.White,
                    modifier = Modifier.size(28.dp)
                )
            }

        }

    }
}