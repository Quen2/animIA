package com.animia.mvp.data.remote.groq

import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST

interface GroqApi {
    @POST("openai/v1/chat/completions")
    suspend fun chatCompletions(
        @Header("Authorization") authorization: String,
        @Body request: GroqChatRequest
    ): GroqChatResponse

    @POST("openai/v1/chat/completions")
    suspend fun chatCompletionsVision(
        @Header("Authorization") authorization: String,
        @Body request: GroqVisionRequest
    ): GroqChatResponse
}
