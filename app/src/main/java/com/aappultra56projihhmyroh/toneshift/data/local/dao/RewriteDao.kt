package com.aappultra56projihhmyroh.toneshift.data.local.dao

import androidx.room.*
import com.aappultra56projihhmyroh.toneshift.data.local.entity.RewriteEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface RewriteDao {
    @Query("SELECT * FROM rewrites ORDER BY timestamp DESC")
    fun getAllRewrites(): Flow<List<RewriteEntity>>

    @Query("SELECT * FROM rewrites WHERE isFavorite = 1 ORDER BY timestamp DESC")
    fun getFavoriteRewrites(): Flow<List<RewriteEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRewrite(rewrite: RewriteEntity)

    @Update
    suspend fun updateRewrite(rewrite: RewriteEntity)

    @Delete
    suspend fun deleteRewrite(rewrite: RewriteEntity)

    @Query("DELETE FROM rewrites")
    suspend fun deleteAllRewrites()

    @Query("DELETE FROM rewrites WHERE isFavorite = 0")
    suspend fun clearHistory()
}
