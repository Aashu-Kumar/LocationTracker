package com.aashu.locationtracker.ui.history

import android.content.Intent
import android.location.Location
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.aashu.locationtracker.R
import com.aashu.locationtracker.ui.map.MapActivity
import com.aashu.locationtracker.viewmodel.LocationViewModel
import kotlinx.coroutines.launch

class HistoryActivity : AppCompatActivity() {

    private val viewModel: LocationViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_history)

        val recyclerView =
            findViewById<RecyclerView>(R.id.recyclerView)

        recyclerView.layoutManager =
            LinearLayoutManager(this)

        lifecycleScope.launch {

            viewModel.allSessions.collect { sessions ->

                val distanceMap =
                    mutableMapOf<Long, Float>()

                for (session in sessions) {

                    val locations =
                        viewModel.getLocationsForSession(
                            session.sessionId
                        )

                    var totalDistance = 0f

                    for (i in 0 until locations.size - 1) {

                        val results = FloatArray(1)

                        Location.distanceBetween(
                            locations[i].latitude,
                            locations[i].longitude,
                            locations[i + 1].latitude,
                            locations[i + 1].longitude,
                            results
                        )

                        totalDistance += results[0]
                    }

                    distanceMap[session.sessionId] =
                        totalDistance
                }

                recyclerView.adapter =
                    HistoryAdapter(
                        sessions,
                        distanceMap
                    ) { session ->

                        val intent =
                            Intent(
                                this@HistoryActivity,
                                MapActivity::class.java
                            )

                        intent.putExtra(
                            "sessionId",
                            session.sessionId
                        )

                        startActivity(intent)
                    }
            }
        }
    }
}