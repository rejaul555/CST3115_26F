
package com.example.techfix.ui.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.example.techfix.data.local.TaskEntity
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapUiSettings
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState

@Composable
fun MapScreen(
    tasks: List<TaskEntity>,
    selectedTaskId: Int? = null,
    modifier: Modifier = Modifier
) {
    val ottawa = LatLng(45.38, -75.79)

    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(
            ottawa,
            10f
        )
    }

    val selectedTask = tasks.firstOrNull {
        it.id == selectedTaskId
    }

    LaunchedEffect(selectedTaskId, tasks) {
        selectedTask?.let { task ->
            cameraPositionState.animate(
                CameraUpdateFactory.newLatLngZoom(
                    LatLng(task.latitude, task.longitude),
                    15f
                )
            )
        }
    }

    GoogleMap(
        modifier = modifier.fillMaxSize(),
        cameraPositionState = cameraPositionState,
        uiSettings = MapUiSettings(
            zoomControlsEnabled = true,
            compassEnabled = true,
            mapToolbarEnabled = true
        )
    ) {
        tasks.forEach { task ->
            val markerState = remember(task.id) {
                MarkerState(
                    position = LatLng(
                        task.latitude,
                        task.longitude
                    )
                )
            }

            Marker(
                state = markerState,
                title = task.clientName,
                snippet = "${task.address} - ${task.description}"
            )
        }
    }
}
