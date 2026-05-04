package taskmanager.api;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Main facade for the Smart Task Manager API.
 */
public interface TaskManager {
    /**
     * Adds a new task to the system asynchronously.
     *
     * @param task the task to add
     * @return a Mono that completes when the task is saved
     */
    Mono<Void> addTask(Task task);

    /**
     * Removes a task by its unique ID.
     *
     * @param taskId the ID of the task to remove
     * @return a Mono that completes when the task is removed
     */
    Mono<Void> removeTask(String taskId);

    /**
     * Retrieves all tasks currently managed by the system.
     *
     * @return a Flux of tasks
     */
    Flux<Task> getTasks();

    /**
     * Fetches weather information for a location.
     *
     * @param location the city or area name
     * @return a Mono containing weather forecast data
     */
    Mono<WeatherForecast> fetchWeather(String location);

    /**
     * Provides access to scheduling logic.
     *
     * @return the schedule planner instance
     */
    SchedulePlanner getPlanner();

    /**
     * Fluent builder for constructing a TaskManager.
     */
    interface TaskManagerBuilder {
        /**
         * Sets the API key used by the weather service.
         *
         * @param apiKey weather API key
         * @return the same builder instance
         */
        TaskManagerBuilder withWeatherApiKey(String apiKey);

        /**
         * Sets a storage path for future file-based persistence.
         *
         * @param path storage path
         * @return the same builder instance
         */
        TaskManagerBuilder withStoragePath(String path);

        /**
         * Builds a TaskManager instance.
         *
         * @return configured TaskManager
         */
        TaskManager build();
    }
}
