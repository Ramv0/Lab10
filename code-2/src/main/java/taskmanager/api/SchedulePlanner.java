package taskmanager.api;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Interface for weather-aware scheduling logic.
 */
public interface SchedulePlanner {
    /**
     * Evaluates one task against a weather forecast.
     *
     * @param task the task to evaluate
     * @param forecast the current weather forecast
     * @return a Mono containing the scheduling recommendation
     */
    Mono<ScheduleRecommendation> getRecommendation(Task task, WeatherForecast forecast);

    /**
     * Evaluates multiple tasks and returns a stream of recommendations.
     *
     * @param tasks tasks to evaluate
     * @param location weather location context
     * @return a Flux of scheduling recommendations
     */
    Flux<ScheduleRecommendation> getAllRecommendations(Flux<Task> tasks, String location);
}
