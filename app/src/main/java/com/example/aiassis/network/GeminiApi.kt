package com.example.aiassis.network


import com.example.aiassis.model.ChatRequest
import com.example.aiassis.model.ChatResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST

interface OpenRouterApi {

    @Headers(
        "Content-Type: application/json",
        "Authorization: Bearer Your_API_Key"
    )
    @POST("api/v1/chat/completions")
    suspend fun sendMessage(
        @Body request: ChatRequest
    ): Response<ChatResponse>
}