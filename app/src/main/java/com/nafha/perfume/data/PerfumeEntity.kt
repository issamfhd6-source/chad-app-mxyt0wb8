package com.nafha.perfume.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "perfumes")
data class PerfumeEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val brand: String,
    val family: String,
    val topNotes: String,
    val middleNotes: String,
    val baseNotes: String,
    val season: String,
    val description: String
)
