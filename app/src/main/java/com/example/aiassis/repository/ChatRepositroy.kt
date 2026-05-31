package com.example.aiassis.repository


import com.example.aiassis.model.ChatRequest
import com.example.aiassis.model.Message
import com.example.aiassis.network.RetrofitInstance
class ChatRepository {

    suspend fun sendMessage(message: String): String {

        return try {

            val request = ChatRequest(
                model = "openai/gpt-3.5-turbo",
                messages = listOf(
                    Message(
                        role = "user",
                        content = message
                    )
                )
            )

            val response =
                RetrofitInstance.api.sendMessage(request)

            if (response.isSuccessful) {

                response.body()
                    ?.choices
                    ?.firstOrNull()
                    ?.message
                    ?.content
                    ?: "No response"

            } else {

                "Error: ${response.code()}"
            }

        } catch (e: Exception) {

            "Exception: ${e.message}"
        }
    }
}