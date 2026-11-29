package com.example.weatherapp

import java.time.LocalTime
import org.junit.Assert.assertEquals
import org.junit.Test

class WeatherReportTest {

    @Test
    fun formatTemperature_fahrenheit() {
        val r = WeatherReport("Singapore", 25.0, "Sunny", LocalTime.of(14, 15))
        assertEquals("77.0°F", r.formatTemperature(TemperatureUnit.FAHRENHEIT))
    }

    @Test
    fun hourlyReport_addsHourPrefix() {
        val r = HourlyWeatherReport("Singapore", 25.0, "Sunny",
            LocalTime.of(14, 15), LocalTime.of(15, 0), 10)
        assertEquals("3 PM: 25.0°C", r.formatTemperature(TemperatureUnit.CELSIUS))
    }
}
