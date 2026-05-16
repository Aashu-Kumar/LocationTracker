package com.aashu.locationtracker.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.aashu.locationtracker.data.db.AppDatabase
import com.aashu.locationtracker.data.model.LocationPoint
import com.aashu.locationtracker.data.model.TrackingSession
import com.aashu.locationtracker.data.repository.LocationRepository
import kotlinx.coroutines.launch

class LocationViewModel(application: Application) :
    AndroidViewModel(application) {

    private val repository: LocationRepository

    val allSessions by lazy {
        repository.getAllSessions()
    }

    init {

        val dao = AppDatabase
            .getDatabase(application)
            .locationDao()

        repository = LocationRepository(dao)
    }

    fun insertLocation(locationPoint: LocationPoint) {

        viewModelScope.launch {
            repository.insertLocation(locationPoint)
        }
    }

    fun insertSession(
        session: TrackingSession,
        onInserted: (Long) -> Unit
    ) {

        viewModelScope.launch {

            val sessionId = repository.insertSession(session)

            onInserted(sessionId)
        }
    }


    fun updateSessionEndTime(
        sessionId: Long
    ) {

        viewModelScope.launch {

            repository.updateSessionEndTime(
                sessionId,
                System.currentTimeMillis()
            )
        }
    }


    suspend fun getLocationsForSession(
        sessionId: Long
    ) = repository.getLocationsForSession(sessionId)
}