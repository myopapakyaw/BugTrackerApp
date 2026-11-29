package com.example.weatherapp

import org.junit.Assert.assertEquals
import org.junit.Test

class TemperatureConverterTest {

    private val delta = 0.001

    @Test
    fun celsiusToFahrenheit_freezingPoint() {
        assertEquals(32.0, TemperatureConverter.celsiusToFahrenheit(0.0), delta)
    }

    @Test
    fun celsiusToFahrenheit_boilingPoint() {
        assertEquals(212.0, TemperatureConverter.celsiusToFahrenheit(100.0), delta)
    }

    @Test
    fun celsiusToFahrenheit_minus40_bothScalesMeet() {
        assertEquals(-40.0, TemperatureConverter.celsiusToFahrenheit(-40.0), delta)
    }

    @Test
    fun fahrenheitToCelsius_freezingPoint() {
        assertEquals(0.0, TemperatureConverter.fahrenheitToCelsius(32.0), delta)
    }

    @Test
    fun fahrenheitToCelsius_bodyTemperature() {
        assertEquals(37.0, TemperatureConverter.fahrenheitToCelsius(98.6), delta)
    }

    @Test
    fun roundTrip_returnsOriginalValue() {
        val original = 23.5
        val result = TemperatureConverter.fahrenheitToCelsius(
            TemperatureConverter.celsiusToFahrenheit(original)
        )
        assertEquals(original, result, delta)
    }
}
