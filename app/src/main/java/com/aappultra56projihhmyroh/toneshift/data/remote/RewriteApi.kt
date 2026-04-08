package com.aappultra56projihhmyroh.toneshift.data.remote

import com.aappultra56projihhmyroh.toneshift.domain.model.RewriteResult
import retrofit2.http.Body
import retrofit2.http.POST

interface RewriteApi {
    @POST("rewrite")
    suspend fun rewriteText(
        @Body request: RewriteRequest
    ): List<RewriteResult>
}

data class RewriteRequest(
    val text: String,
    val tones: List<String>,
    val intensity: String
)
