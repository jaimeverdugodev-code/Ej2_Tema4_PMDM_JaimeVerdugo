package com.example.tiendasdecdiz.ui.screens

import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext

@Composable
fun SensorsScreen() {
    val context = LocalContext.current
    val sensorManager = context.getSystemService(SensorManager::class.java)

    var accelerometerData by remember { mutableStateOf("Accelerometer: ") }
    var gyroscopeData by remember { mutableStateOf("Gyroscope: ") }
    var lightData by remember { mutableStateOf("Light: ") }

    val accelerometerListener = object : SensorEventListener {
        override fun onSensorChanged(event: SensorEvent?) {
            event?.let {
                accelerometerData = "Accelerometer: X=${it.values[0]}, Y=${it.values[1]}, Z=${it.values[2]}"
            }
        }

        override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
    }

    val gyroscopeListener = object : SensorEventListener {
        override fun onSensorChanged(event: SensorEvent?) {
            event?.let {
                gyroscopeData = "Gyroscope: X=${it.values[0]}, Y=${it.values[1]}, Z=${it.values[2]}"
            }
        }

        override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
    }

    val lightListener = object : SensorEventListener {
        override fun onSensorChanged(event: SensorEvent?) {
            event?.let {
                lightData = "Light: ${it.values[0]}"
            }
        }

        override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
    }

    DisposableEffect(Unit) {
        val accelerometer = sensorManager?.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
        val gyroscope = sensorManager?.getDefaultSensor(Sensor.TYPE_GYROSCOPE)
        val light = sensorManager?.getDefaultSensor(Sensor.TYPE_LIGHT)

        sensorManager?.registerListener(accelerometerListener, accelerometer, SensorManager.SENSOR_DELAY_NORMAL)
        sensorManager?.registerListener(gyroscopeListener, gyroscope, SensorManager.SENSOR_DELAY_NORMAL)
        sensorManager?.registerListener(lightListener, light, SensorManager.SENSOR_DELAY_NORMAL)

        onDispose {
            sensorManager?.unregisterListener(accelerometerListener)
            sensorManager?.unregisterListener(gyroscopeListener)
            sensorManager?.unregisterListener(lightListener)
        }
    }

    Column {
        Text(text = accelerometerData)
        Text(text = gyroscopeData)
        Text(text = lightData)
    }
}
