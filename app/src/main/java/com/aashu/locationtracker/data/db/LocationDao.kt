package com.aashu.locationtracker.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.aashu.locationtracker.data.model.LocationPoint
import com.aashu.locationtracker.data.model.TrackingSession
import kotlinx.coroutines.flow.Flow

@Dao
interface LocationDao {

    @Insert
    suspend fun insertLocation(locationPoint: LocationPoint)

    @Insert
    suspend fun insertSession(session: TrackingSession): Long

    @Query("""
    UPDATE tracking_sessions
    SET endTime = :endTime
    WHERE sessionId = :sessionId
""")
    suspend fun updateSessionEndTime(
        sessionId: Long,
        endTime: Long
    )

    @Query("SELECT * FROM tracking_sessions ORDER BY startTime DESC")
    fun getAllSessions(): Flow<List<TrackingSession>>

    @Query("SELECT * FROM location_points WHERE sessionId = :sessionId")
    suspend fun getLocationsForSession(sessionId: Long): List<LocationPoint>
}