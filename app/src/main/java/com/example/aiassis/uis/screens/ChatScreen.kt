package com.example.aiassistant.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.aiassis.uis.components.ChatBubble
import com.example.aiassis.uis.components.MessageInput
import com.example.aiassis.uis.components.MessageList
import com.example.aiassis.uis.components.TopBar

import com.example.aiassis.viewmodel.ChatViewModel

@Composable
fun ChatScreen( modifier: Modifier = Modifier,
    viewModel: ChatViewModel = viewModel()
) {

    Scaffold(
        topBar = {
            TopBar()
        }
    ) { paddingValues ->


        Column(
            modifier = Modifier.fillMaxSize()
                .padding(paddingValues)
                .imePadding()
        ) {



            MessageList(
                modifier = Modifier.weight(1f),
                messageList = viewModel.messages
            )

            MessageInput(


                onSend = {

                    viewModel.sendMessage(it)
                }

            )
        }

    }


}