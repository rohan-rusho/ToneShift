package com.aappultra56projihhmyroh.toneshift.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "rewrites")
data class RewriteEntity(
    @PrimaryKey val id: String,
    val originalText: String,
    val rewrittenText: String,
    val tone: String,
    val intensity: String,
    val timestamp: Long,
    val isFavorite: Boolean = false
)
