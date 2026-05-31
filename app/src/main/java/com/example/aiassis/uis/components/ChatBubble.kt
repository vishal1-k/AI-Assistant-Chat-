package com.example.aiassis.uis.components



import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.aiassis.model.ChatMessage


@Composable
fun ChatBubble(message: ChatMessage) {

    val isModel = !message.isUser

    Row(
        modifier = Modifier.fillMaxWidth(),
       verticalAlignment = Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier.fillMaxWidth()

        ){
            Box(
                modifier = Modifier
                .align(if(isModel) Alignment.BottomStart else Alignment.BottomEnd)
                .padding(
                    start = if(isModel) 8.dp else 70.dp,
                    end =  if (isModel) 70.dp else 8.dp,
                    top = 8.dp,
                    bottom = 8.dp
                )
                    .clip(RoundedCornerShape(24.dp))
                .background(
                    if (message.isUser)
                        MaterialTheme.colorScheme.primary
                    else
                        Color.DarkGray,
                    RoundedCornerShape(16.dp)
                )
                .padding(16.dp)
        ) {

         SelectionContainer {
             Text(
                 text = message.text,
                 color = Color.White,
                 fontWeight = FontWeight.W500
             )
         }

        }

    }
    }
}