package com.aashu.locationtracker.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "location_points")
data class LocationPoint(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val sessionId: Long,

    val latitude: Double,

    val longitude: Double,

    val timestamp: Long
)