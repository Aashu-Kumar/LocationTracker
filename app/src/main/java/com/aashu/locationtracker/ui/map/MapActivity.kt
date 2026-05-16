package com.aashu.locationtracker.ui.map

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.aashu.locationtracker.R
import com.aashu.locationtracker.viewmodel.LocationViewModel
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.PolylineOptions
import kotlinx.coroutines.launch
import com.google.android.gms.maps.model.MarkerOptions

class MapActivity :
    AppCompatActivity(),
    OnMapReadyCallback {

    private lateinit var mMap: GoogleMap

    private val viewModel: LocationViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_map)

        val mapFragment =
            supportFragmentManager.findFragmentById(R.id.map)
                    as SupportMapFragment

        mapFragment.getMapAsync(this)
    }

    override fun onMapReady(googleMap: GoogleMap) {

        mMap = googleMap

        val sessionId =
            intent.getLongExtra("sessionId", -1)

        lifecycleScope.launch {

            val locations =
                viewModel.getLocationsForSession(sessionId)

            val latLngList =
                locations.map {

                    LatLng(
                        it.latitude,
                        it.longitude
                    )
                }

            if (latLngList.isNotEmpty()) {

                mMap.addMarker(
                    MarkerOptions()
                        .position(latLngList.first())
                        .title("Start")
                )

                mMap.addMarker(
                    MarkerOptions()
                        .position(latLngList.last())
                        .title("End")
                )

                mMap.addPolyline(
                    PolylineOptions()
                        .addAll(latLngList)
                )

                mMap.moveCamera(
                    CameraUpdateFactory.newLatLngZoom(
                        latLngList[0],
                        15f
                    )
                )
            }
        }
    }
}