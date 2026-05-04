package taskmanager.api;

/**
 * Represents weather information used by the scheduling logic.
 *
 * @param temperature current temperature in Celsius
 * @param condition textual weather condition
 * @param humidity humidity percentage
 * @param isDangerous true if the weather is unsafe for sensitive tasks
 */
public record WeatherForecast(double temperature, String condition, int humidity, boolean isDangerous) {}
