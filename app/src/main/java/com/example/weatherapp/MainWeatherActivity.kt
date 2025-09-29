package com.example.weatherapp

import android.content.Intent
import android.os.Bundle
import android.view.WindowManager
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainWeatherActivity : AppCompatActivity() {

    private lateinit var tvTemperature: TextView
    private lateinit var tvHumidity: TextView
    private lateinit var tvCondition: TextView
    private lateinit var tvLocation: TextView
    private lateinit var btnViewForecast: Button
    private lateinit var btnLogout: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // BLOQUEAR captura de pantalla
        window.setFlags(
            WindowManager.LayoutParams.FLAG_SECURE,
            WindowManager.LayoutParams.FLAG_SECURE
        )

        setContentView(R.layout.activity_main_weather)

        initViews()
        loadWeatherData()
        setupClickListeners()
    }

    private fun initViews() {
        tvTemperature = findViewById(R.id.tvTemperature)
        tvHumidity = findViewById(R.id.tvHumidity)
        tvCondition = findViewById(R.id.tvCondition)
        tvLocation = findViewById(R.id.tvLocation)
        btnViewForecast = findViewById(R.id.btnViewForecast)
        btnLogout = findViewById(R.id.btnLogout)
    }

    private fun loadWeatherData() {
        // Datos simulados del clima
        tvLocation.text = "Tuxtla, Chiapas"
        tvTemperature.text = "28°C"
        tvHumidity.text = "Humedad: 65%"
        tvCondition.text = "Parcialmente nublado"
    }

    private fun setupClickListeners() {
        btnViewForecast.setOnClickListener {
            val intent = Intent(this, ForecastActivity::class.java)
            startActivity(intent)
        }

        btnLogout.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}