package com.example.weatherapp

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButtonToggleGroup
import java.time.LocalTime

class MainActivity : AppCompatActivity() {

    private val report = HourlyWeatherReport(
        city = "Singapore",
        temperatureCelsius = 31.0,
        condition = "Sunny",
        updatedAt = LocalTime.of(14, 15),
        forecastHour = LocalTime.of(15, 0),
        precipitationChance = 10
    )

    private var unit = TemperatureUnit.CELSIUS

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toggle = findViewById<MaterialButtonToggleGroup>(R.id.unitToggle)
        toggle.check(R.id.btnCelsius)

        toggle.addOnButtonCheckedListener { _, checkedId, isChecked ->
            if (isChecked) {
                unit = if (checkedId == R.id.btnCelsius) {
                    TemperatureUnit.CELSIUS
                } else {
                    TemperatureUnit.FAHRENHEIT
                }
                render()
            }
        }

        render()
    }

    private fun render() {
        findViewById<TextView>(R.id.tvCity).text = report.city
        findViewById<TextView>(R.id.tvCondition).text = report.condition
        findViewById<TextView>(R.id.tvUpdated).text = report.formatUpdateTime()

        val tempView = findViewById<TextView>(R.id.tvTemperature)
        tempView.text = report.formatTemperature(unit)
        tempView.contentDescription = report.accessibilityDescription(unit)
    }
}
