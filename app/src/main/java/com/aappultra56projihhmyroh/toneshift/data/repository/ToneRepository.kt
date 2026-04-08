package com.aappultra56projihhmyroh.toneshift.data.repository

import com.aappultra56projihhmyroh.toneshift.data.local.dao.RewriteDao
import com.aappultra56projihhmyroh.toneshift.data.local.entity.RewriteEntity
import com.aappultra56projihhmyroh.toneshift.data.remote.RewriteApi
import com.aappultra56projihhmyroh.toneshift.data.remote.RewriteRequest
import com.aappultra56projihhmyroh.toneshift.domain.model.RewriteResult
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID

class ToneRepository(
    private val api: RewriteApi,
    private val dao: RewriteDao
) {
    private val generativeModel = GenerativeModel(
        modelName = "gemini-1.5-flash",
        apiKey = "REPLACE_WITH_YOUR_API_KEY"
    )

    fun getHistory(): Flow<List<RewriteResult>> = dao.getAllRewrites().map { entities ->
        entities.map { it.toDomain() }
    }

    fun getFavorites(): Flow<List<RewriteResult>> = dao.getFavoriteRewrites().map { entities ->
        entities.map { it.toDomain() }
    }

    suspend fun rewriteText(text: String, tones: List<String>, intensity: String): List<RewriteResult> {
        return try {
            val results = mutableListOf<RewriteResult>()
            
            for (tone in tones) {
                val prompt = "Rewrite the following text with a $tone tone and $intensity intensity. " +
                        "Original text: \"$text\". " +
                        "Provide only the rewritten text without any additional commentary."

                val response = generativeModel.generateContent(prompt)
                val rewrittenText = response.text ?: continue
                
                val result = RewriteResult(
                    id = UUID.randomUUID().toString(),
                    originalText = text,
                    rewrittenText = rewrittenText.trim(),
                    tone = tone,
                    intensity = intensity
                )
                results.add(result)
                saveToHistory(result)
            }
            results
        } catch (e: Exception) {
            // Fallback to mock if API fails or is not configured
            val mockResults = tones.map { tone ->
                RewriteResult(
                    id = UUID.randomUUID().toString(),
                    originalText = text,
                    rewrittenText = generateMockRewrittenText(text, tone, intensity),
                    tone = tone,
                    intensity = intensity
                )
            }
            mockResults.forEach { saveToHistory(it) }
            mockResults
        }
    }

    private fun generateMockRewrittenText(text: String, tone: String, intensity: String): String {
        return when (tone) {
            "Professional" -> "I would like to formally suggest that we $text at your earliest convenience."
            "Casual" -> "Hey! Just thinking we could maybe $text whenever you're free."
            "Friendly" -> "It would be wonderful if we could $text together! Let me know what you think."
            "Poetic" -> "Like a whisper in the wind, let us $text under the silver moon."
            else -> "Rewritten version of '$text' in $tone tone."
        }
    }

    suspend fun saveToHistory(result: RewriteResult) {
        dao.insertRewrite(result.toEntity())
    }

    suspend fun toggleFavorite(result: RewriteResult) {
        val updated = result.copy(isFavorite = !result.isFavorite)
        dao.updateRewrite(updated.toEntity())
    }

    suspend fun deleteRewrite(result: RewriteResult) {
        dao.deleteRewrite(result.toEntity())
    }

    suspend fun clearHistory() {
        dao.clearHistory()
    }

    private fun RewriteEntity.toDomain() = RewriteResult(
        id = id,
        originalText = originalText,
        rewrittenText = rewrittenText,
        tone = tone,
        intensity = intensity,
        timestamp = timestamp,
        isFavorite = isFavorite
    )

    private fun RewriteResult.toEntity() = RewriteEntity(
        id = id,
        originalText = originalText,
        rewrittenText = rewrittenText,
        tone = tone,
        intensity = intensity,
        timestamp = timestamp,
        isFavorite = isFavorite
    )
}
