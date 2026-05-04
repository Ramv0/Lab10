package taskmanager.impl;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import taskmanager.api.SchedulePlanner;
import taskmanager.api.ScheduleRecommendation;
import taskmanager.api.Task;
import taskmanager.api.WeatherForecast;

/**
 * Default weather-aware scheduling planner.
 */
public class DefaultSchedulePlanner implements SchedulePlanner {

    /**
     * Generates a recommendation for a single task using the given forecast.
     *
     * @param task the task to evaluate
     * @param forecast the weather forecast
     * @return a Mono containing the recommendation
     */
    @Override
    public Mono<ScheduleRecommendation> getRecommendation(Task task, WeatherForecast forecast) {
        boolean shouldReschedule = task.isWeatherSensitive() && forecast.isDangerous();
        String message = shouldReschedule
                ? "Weather may be unsafe for this task."
                : "Weather is safe for this task.";
        String action = shouldReschedule ? "Reschedule the task" : "Proceed as planned";

        return Mono.just(new ScheduleRecommendation(
                String.valueOf(task.id()),
                message,
                shouldReschedule,
                action
        ));
    }

    /**
     * Generates recommendations for a stream of tasks.
     *
     * @param tasks tasks to evaluate
     * @param location location used for weather context
     * @return a Flux of recommendations
     */
    @Override
    public Flux<ScheduleRecommendation> getAllRecommendations(Flux<Task> tasks, String location) {
        WeatherForecast forecast = new WeatherForecast(28.0, "Clear Skies", 40, false);
        return tasks.flatMap(task -> getRecommendation(task, forecast));
    }
}
