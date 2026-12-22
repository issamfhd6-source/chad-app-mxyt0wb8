package com.nafha.perfume.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface PerfumeDao {
    @Query("SELECT * FROM perfumes ORDER BY id DESC")
    fun getAllPerfumes(): Flow<List<PerfumeEntity>>

    @Query("SELECT * FROM perfumes WHERE name LIKE '%' || :searchQuery || '%' OR family LIKE '%' || :searchQuery || '%'")
    fun searchPerfumes(searchQuery: String): Flow<List<PerfumeEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPerfume(perfume: PerfumeEntity)

    @Query("SELECT COUNT(*) FROM perfumes")
    suspend fun getCount(): Int
}
