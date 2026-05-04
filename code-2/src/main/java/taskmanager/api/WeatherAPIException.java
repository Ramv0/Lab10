package taskmanager.api;

/**
 * Thrown when weather data cannot be fetched or processed correctly.
 */
public class WeatherAPIException extends Exception {
    /**
     * Creates a weather API exception with a meaningful message.
     *
     * @param message explanation of the weather API error
     */
    public WeatherAPIException(String message) {
        super(message);
    }
}
