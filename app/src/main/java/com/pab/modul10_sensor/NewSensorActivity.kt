package com.pab.modul10_sensor

import android.content.Context
import android.graphics.Color
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.hardware.camera2.CameraManager
import android.os.Build
import android.os.Bundle
import android.os.VibrationEffect
import android.os.Vibrator
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class NewSensorActivity : AppCompatActivity(), SensorEventListener {

    private lateinit var sensorManager: SensorManager
    private var lightSensor: Sensor? = null
    private lateinit var newSensorLayout: LinearLayout
    private lateinit var newSensorText: TextView
    private lateinit var vibrator: Vibrator
    private lateinit var cameraManager: CameraManager
    private var cameraId: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_new_sensor)

        newSensorLayout = findViewById(R.id.new_sensor_layout)
        newSensorText = findViewById(R.id.new_sensor_text)

        sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
        lightSensor = sensorManager.getDefaultSensor(Sensor.TYPE_LIGHT)

        vibrator = getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
        cameraManager = getSystemService(Context.CAMERA_SERVICE) as CameraManager
        initCameraId()

        if (lightSensor == null) {
            newSensorText.text = "Sensor Cahaya tidak ditemukan!"
        }
    }

    private fun initCameraId() {
        try {
            cameraId = cameraManager.cameraIdList.firstOrNull()
        } catch (_: Exception) {
            cameraId = null
        }
    }

    override fun onResume() {
        super.onResume()
        lightSensor?.let {
            sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_NORMAL)
        }
    }

    override fun onPause() {
        super.onPause()
        sensorManager.unregisterListener(this)
        turnOffFlash()
    }

    override fun onSensorChanged(event: SensorEvent?) {
        if (event?.sensor?.type == Sensor.TYPE_LIGHT) {
            val lightValue = event.values[0]
            if (lightValue < 50) { // Kondisi gelap
                newSensorLayout.setBackgroundColor(Color.BLACK)
                newSensorText.setTextColor(Color.WHITE)
                newSensorText.text = "Ruangan Gelap"
                vibrateOnce(200)
                turnOnFlash()
            } else { // Kondisi terang
                newSensorLayout.setBackgroundColor(Color.WHITE)
                newSensorText.setTextColor(Color.BLACK)
                newSensorText.text = "Ruangan Terang"
                turnOffFlash()
            }
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {
        // Tidak digunakan
    }

    private fun turnOnFlash() = setFlashlight(true)
    private fun turnOffFlash() = setFlashlight(false)

    private fun setFlashlight(status: Boolean) {
        val id = cameraId ?: return
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                cameraManager.setTorchMode(id, status)
            }
        } catch (_: Exception) {
            // Abaikan jika gagal
        }
    }

    private fun vibrateOnce(durationMs: Long) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            vibrator.vibrate(
                VibrationEffect.createOneShot(durationMs, VibrationEffect.DEFAULT_AMPLITUDE)
            )
        } else {
            @Suppress("DEPRECATION")
            vibrator.vibrate(durationMs)
        }
    }
}