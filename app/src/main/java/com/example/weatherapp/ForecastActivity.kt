package com.example.weatherapp

import android.os.Bundle
import android.view.WindowManager
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ForecastActivity : AppCompatActivity() {

    private lateinit var llForecastContainer: LinearLayout
    private lateinit var btnBack: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // BLOQUEAR captura de pantalla
        window.setFlags(
            WindowManager.LayoutParams.FLAG_SECURE,
            WindowManager.LayoutParams.FLAG_SECURE
        )

        setContentView(R.layout.activity_forecast)

        initViews()
        loadForecastData()
        setupClickListeners()
    }

    private fun initViews() {
        llForecastContainer = findViewById(R.id.llForecastContainer)
        btnBack = findViewById(R.id.btnBack)
    }

    private fun loadForecastData() {
        val forecastData = listOf(
            ForecastItem("Hoy", "28°C", "Parcialmente nublado", "60%"),
            ForecastItem("Mañana", "31°C", "Soleado", "45%"),
            ForecastItem("Pasado mañana", "26°C", "Lluvia ligera", "80%")
        )

        for (item in forecastData) {
            val dayView = createForecastDayView(item)
            llForecastContainer.addView(dayView)
        }
    }

    private fun createForecastDayView(forecast: ForecastItem): LinearLayout {
        val dayContainer = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 24, 32, 24)
        }

        val tvDay = TextView(this).apply {
            text = forecast.day
            textSize = 18f
            setTextColor(resources.getColor(android.R.color.black, null))
        }

        val tvTemp = TextView(this).apply {
            text = forecast.temperature
            textSize = 24f
            setTextColor(resources.getColor(android.R.color.holo_orange_dark, null))
        }

        val tvCondition = TextView(this).apply {
            text = forecast.condition
            textSize = 16f
            setTextColor(resources.getColor(android.R.color.darker_gray, null))
        }

        val tvHumidity = TextView(this).apply {
            text = "Humedad: ${forecast.humidity}"
            textSize = 14f
            setTextColor(resources.getColor(android.R.color.darker_gray, null))
        }

        dayContainer.addView(tvDay)
        dayContainer.addView(tvTemp)
        dayContainer.addView(tvCondition)
        dayContainer.addView(tvHumidity)

        return dayContainer
    }

    private fun setupClickListeners() {
        btnBack.setOnClickListener {
            finish() // Volver a la pantalla anterior
        }
    }

    data class ForecastItem(
        val day: String,
        val temperature: String,
        val condition: String,
        val humidity: String
    )
}