package com.example.aiassis.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aiassis.model.ChatMessage
import com.example.aiassis.repository.ChatRepository


import kotlinx.coroutines.launch

class ChatViewModel : ViewModel() {

    private val repository = ChatRepository()

    var messages = mutableStateListOf<ChatMessage>()

    fun sendMessage(question: String) {

        messages.add(ChatMessage(question, true))

        viewModelScope.launch {

            try {

                val response = repository.sendMessage(question)

                messages.add(
                    ChatMessage(response, false)
                )

            } catch (e: Exception) {

                messages.add(
                    ChatMessage("Error: ${e.message}", false)
                )
            }
        }
    }
}