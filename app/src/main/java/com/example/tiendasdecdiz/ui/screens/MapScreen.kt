package com.example.tiendasdecdiz.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import com.example.tiendasdecdiz.model.getTiendas
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.LatLngBounds
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.rememberCameraPositionState
import com.google.maps.android.compose.rememberMarkerState

@Composable
fun MapScreen() {
    val tiendas = getTiendas()
    val cameraPositionState = rememberCameraPositionState()

    val boundsBuilder = remember { LatLngBounds.Builder() }
    tiendas.forEach { tienda ->
        boundsBuilder.include(LatLng(tienda.latitud, tienda.longitud))
    }
    val bounds = boundsBuilder.build()

    LaunchedEffect(key1 = bounds) {
        cameraPositionState.move(CameraUpdateFactory.newLatLngBounds(bounds, 100))
    }

    GoogleMap(
        cameraPositionState = cameraPositionState
    ) {
        tiendas.forEach { tienda ->
            Marker(
                state = rememberMarkerState(position = LatLng(tienda.latitud, tienda.longitud)),
                title = tienda.nombre,
                snippet = tienda.calle,
                icon = BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_GREEN)
            )
        }
    }
}
