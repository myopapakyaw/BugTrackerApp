package com.example.weatherapp

import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.Locale

enum class TemperatureUnit { CELSIUS, FAHRENHEIT }

object TemperatureConverter {
    fun celsiusToFahrenheit(celsius: Double): Double = celsius * 9.0 / 5.0 + 32.0
    fun fahrenheitToCelsius(fahrenheit: Double): Double = (fahrenheit - 32.0) * 5.0 / 9.0
}

open class WeatherReport(
    val city: String,
    val temperatureCelsius: Double,
    val condition: String,
    val updatedAt: LocalTime
) {
    open fun formatTemperature(unit: TemperatureUnit): String = when (unit) {
        TemperatureUnit.CELSIUS ->
            String.format(Locale.US, "%.1f°C", temperatureCelsius)
        TemperatureUnit.FAHRENHEIT ->
            String.format(
                Locale.US, "%.1f°F",
                TemperatureConverter.celsiusToFahrenheit(temperatureCelsius)
            )
    }

    fun formatUpdateTime(): String =
        "Updated " + updatedAt.format(DateTimeFormatter.ofPattern("h:mm a", Locale.US))

    // Full spoken sentence for screen readers such as TalkBack
    open fun accessibilityDescription(unit: TemperatureUnit): String {
        val unitName = if (unit == TemperatureUnit.CELSIUS) "degrees Celsius" else "degrees Fahrenheit"
        val value = if (unit == TemperatureUnit.CELSIUS) temperatureCelsius
        else TemperatureConverter.celsiusToFahrenheit(temperatureCelsius)
        return "$city: ${String.format(Locale.US, "%.0f", value)} $unitName, $condition. ${formatUpdateTime()}"
    }
}

class HourlyWeatherReport(
    city: String,
    temperatureCelsius: Double,
    condition: String,
    updatedAt: LocalTime,
    val forecastHour: LocalTime,
    val precipitationChance: Int
) : WeatherReport(city, temperatureCelsius, condition, updatedAt) {

    override fun formatTemperature(unit: TemperatureUnit): String {
        val hour = forecastHour.format(DateTimeFormatter.ofPattern("h a", Locale.US))
        return "$hour: ${super.formatTemperature(unit)}"
    }

    override fun accessibilityDescription(unit: TemperatureUnit): String =
        super.accessibilityDescription(unit) +
            " Forecast for ${forecastHour.hour}:00, $precipitationChance percent chance of rain."
}
