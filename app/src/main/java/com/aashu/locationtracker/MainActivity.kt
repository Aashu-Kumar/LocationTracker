package com.aashu.locationtracker

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.os.Looper
import android.widget.Button
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import com.aashu.locationtracker.data.model.LocationPoint
import com.aashu.locationtracker.data.model.TrackingSession
import com.aashu.locationtracker.viewmodel.LocationViewModel
import com.google.android.gms.location.*

import android.content.Intent
import com.aashu.locationtracker.ui.history.HistoryActivity

class MainActivity : AppCompatActivity() {

    private lateinit var fusedLocationClient: FusedLocationProviderClient

    private lateinit var locationCallback: LocationCallback

    private val viewModel: LocationViewModel by viewModels()

    private lateinit var tvStatus: TextView
    private lateinit var tvLatitude: TextView
    private lateinit var tvLongitude: TextView

    private lateinit var btnStart: Button
    private lateinit var btnStop: Button

    private var currentSessionId: Long = -1

    private lateinit var btnHistory: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        tvStatus = findViewById(R.id.tvStatus)
        tvLatitude = findViewById(R.id.tvLatitude)
        tvLongitude = findViewById(R.id.tvLongitude)

        btnStart = findViewById(R.id.btnStart)
        btnStop = findViewById(R.id.btnStop)

        fusedLocationClient =
            LocationServices.getFusedLocationProviderClient(this)

        btnStart.setOnClickListener {

            startTracking()
        }

        btnStop.setOnClickListener {

            stopTracking()
        }

        btnHistory = findViewById(R.id.btnHistory)

        btnHistory.setOnClickListener {

            startActivity(
                Intent(this, HistoryActivity::class.java)
            )
        }
    }

    private fun startTracking() {

        if (
            ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {

            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
                100
            )

            return
        }

        tvStatus.text = "Tracking Started"

        val session = TrackingSession(
            startTime = System.currentTimeMillis(),
            endTime = 0
        )

        viewModel.insertSession(session) { sessionId ->

            currentSessionId = sessionId
        }

        val locationRequest =
            LocationRequest.Builder(
                Priority.PRIORITY_HIGH_ACCURACY,
                5000
            ).build()

        locationCallback = object : LocationCallback() {

            override fun onLocationResult(
                locationResult: LocationResult
            ) {

                for (location in locationResult.locations) {

                    tvLatitude.text =
                        "Latitude: ${location.latitude}"

                    tvLongitude.text =
                        "Longitude: ${location.longitude}"

                    val point = LocationPoint(
                        sessionId = currentSessionId,
                        latitude = location.latitude,
                        longitude = location.longitude,
                        timestamp = System.currentTimeMillis()
                    )

                    viewModel.insertLocation(point)
                }
            }
        }

        fusedLocationClient.requestLocationUpdates(
            locationRequest,
            locationCallback,
            Looper.getMainLooper()
        )

        tvStatus.setTextColor(getColor(R.color.accent))
    }

    private fun stopTracking() {

        fusedLocationClient.removeLocationUpdates(
            locationCallback
        )

        if (currentSessionId != -1L) {

            viewModel.updateSessionEndTime(
                currentSessionId
            )
        }

        tvStatus.text = "Tracking Stopped"

        tvStatus.setTextColor(getColor(R.color.danger))
    }
}