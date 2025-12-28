package com.pab.modul10_sensor

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class SensorChoiceActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sensor_choice)

        val btnProximity = findViewById<Button>(R.id.btn_proximity_sensor)
        val btnLight = findViewById<Button>(R.id.btn_light_sensor)

        btnProximity.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }

        btnLight.setOnClickListener {
            startActivity(Intent(this, NewSensorActivity::class.java))
        }
    }
}
