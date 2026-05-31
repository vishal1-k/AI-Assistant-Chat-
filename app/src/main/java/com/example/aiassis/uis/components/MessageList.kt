package com.example.aiassis.uis.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aiassis.R
import com.example.aiassis.model.ChatMessage

@Composable

fun MessageList(modifier: Modifier = Modifier, messageList: List<ChatMessage>){

    if(messageList.isEmpty()){
        Column(
            modifier = modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.logo_ai),
                contentDescription = null,
                modifier = Modifier.size(120.dp).
                padding(bottom = 4.dp)
            )
            Text(text = "Ask Your Questions", fontSize = 22.sp )
        }

    }else {
        LazyColumn(
            modifier = modifier,
            reverseLayout = true
        ) {
            items(messageList.reversed()){

                ChatBubble(message = it)
            }
        }
    }

}
