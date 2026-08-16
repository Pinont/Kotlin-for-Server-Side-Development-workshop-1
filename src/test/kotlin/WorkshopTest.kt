import kotlin.test.Test
import kotlin.test.assertEquals
import org.example.calculateTotalElectronicsPriceOver500
import org.example.countElectronicsOver500
import org.example.Product

class WorkshopTest {

    // --- Tests for Workshop #1: Unit Converter ---

    // celsius input: 20.0
    // expected output: 68.0
    @Test
    fun `test celsiusToFahrenheit with positive value`() {
        val celsiusInput = 20.0
        val expectedFahrenheit = 68.0
        val actualFahrenheit = celsiusToFahrenheit(celsiusInput)
        assertEquals(expectedFahrenheit, actualFahrenheit, 0.001, "20°C should be 68°F")
    }

    // celsius input: 0.0
    // expected output: 32.0
    @Test
    fun `test celsiusToFahrenheit with zero`() {
        val celsiusInput = 0.0
        val expectedFahrenheit = 32.0
        val actualFahrenheit = celsiusToFahrenheit(celsiusInput)
        assertEquals(expectedFahrenheit, actualFahrenheit, 0.001, "0°C should be 32°F")
    }

    // celsius input: -10.0
    // expected output: 14.0
    @Test
    fun `test celsiusToFahrenheit with negative value`() {
        val celsiusInput = -10.0
        val expectedFahrenheit = 14.0
        val actualFahrenheit = celsiusToFahrenheit(celsiusInput)
        assertEquals(expectedFahrenheit, actualFahrenheit, 0.001, "-10°C should be 14°F")
    }

    // test for kilometersToMiles function
    // kilometers input: 1.0
    // expected output: 0.621371
    @Test
    fun `test kilometersToMiles with one kilometer`() {
        val kmInput = 1.0
        val expectedMiles = 0.621371
        val actualMiles = kilometersToMiles(kmInput)
        assertEquals(expectedMiles, actualMiles, 0.000001, "1 km should be 0.621371 miles")
    }

    // --- Tests for Workshop #1: Unit Converter End ---

    // --- Tests for Workshop #2: Data Analysis Pipeline ---

    @Test
    fun `test calculateTotalElectronicsPriceOver500`() {
        val products = listOf(
            Product("Laptop", 35000.0, "Electronics"),
            Product("Keyboard", 499.0, "Electronics"),
            Product("T-shirt", 1000.0, "Apparel")
        )
        // Only Laptop meets criteria (>500 Electronics)
        val expected = 35000.0
        val actual = calculateTotalElectronicsPriceOver500(products)
        assertEquals(expected, actual, 0.001)
    }

    @Test
    fun `test countElectronicsOver500`() {
        val products = listOf(
            Product("Laptop", 35000.0, "Electronics"),
            Product("Keyboard", 499.0, "Electronics"),
            Product("Monitor", 7500.0, "Electronics"),
            Product("T-shirt", 1000.0, "Apparel")
        )
        // Laptop and Monitor meet criteria (>500 Electronics)
        val expected = 2
        val actual = countElectronicsOver500(products)
        assertEquals(expected, actual)
    }

    // --- Tests for Workshop #2: Data Analysis Pipeline End ---
}

// Stubbed functions for Workshop #1 tests to pass
fun celsiusToFahrenheit(celsius: Double): Double = celsius * 9.0 / 5.0 + 32
fun kilometersToMiles(kilometers: Double): Double = kilometers * 0.621371