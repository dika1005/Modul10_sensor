package com.pab.modul10_sensor

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SensorActivity : AppCompatActivity(), SensorEventListener {

    private lateinit var sensorManager: SensorManager
    private var sensor: Sensor? = null
    private lateinit var sensorDataTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sensor)

        sensorDataTextView = findViewById(R.id.sensor_data_textview)
        sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager

        val sensorType = intent.getStringExtra("sensorType")

        sensor = when (sensorType) {
            "accelerometer" -> sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
            "light" -> sensorManager.getDefaultSensor(Sensor.TYPE_LIGHT)
            else -> null
        }

        if (sensor == null) {
            sensorDataTextView.text = "Sensor tidak ditemukan"
        }
    }

    override fun onResume() {
        super.onResume()
        sensor?.also {
            sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_NORMAL)
        }
    }

    override fun onPause() {
        super.onPause()
        sensorManager.unregisterListener(this)
    }

    override fun onSensorChanged(event: SensorEvent?) {
        if (event != null) {
            val values = event.values
            val sensorData = when (event.sensor.type) {
                Sensor.TYPE_ACCELEROMETER -> "Akselerometer:\nX: ${values[0]}\nY: ${values[1]}\nZ: ${values[2]}"
                Sensor.TYPE_LIGHT -> "Intensitas Cahaya: ${values[0]} lx"
                else -> "Data sensor tidak diketahui"
            }
            sensorDataTextView.text = sensorData
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {
        // Tidak digunakan dalam implementasi ini
    }
}