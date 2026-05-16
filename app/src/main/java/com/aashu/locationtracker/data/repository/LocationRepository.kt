package com.aashu.locationtracker.data.repository

import com.aashu.locationtracker.data.db.LocationDao
import com.aashu.locationtracker.data.model.LocationPoint
import com.aashu.locationtracker.data.model.TrackingSession

class LocationRepository(
    private val dao: LocationDao
) {

    suspend fun insertLocation(locationPoint: LocationPoint) {
        dao.insertLocation(locationPoint)
    }

    suspend fun insertSession(session: TrackingSession): Long {
        return dao.insertSession(session)
    }

    fun getAllSessions() = dao.getAllSessions()

    suspend fun getLocationsForSession(sessionId: Long) =
        dao.getLocationsForSession(sessionId)

    suspend fun updateSessionEndTime(
        sessionId: Long,
        endTime: Long
    ) {

        dao.updateSessionEndTime(
            sessionId,
            endTime
        )
    }
}