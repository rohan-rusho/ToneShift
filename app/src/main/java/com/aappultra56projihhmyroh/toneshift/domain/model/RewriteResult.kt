package com.aappultra56projihhmyroh.toneshift.domain.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class RewriteResult(
    val id: String,
    val originalText: String,
    val rewrittenText: String,
    val tone: String,
    val intensity: String,
    val timestamp: Long = System.currentTimeMillis(),
    var isFavorite: Boolean = false
) : Parcelable
