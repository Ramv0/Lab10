package taskmanager.impl;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import taskmanager.api.SchedulePlanner;
import taskmanager.api.Task;
import taskmanager.api.TaskManager;
import taskmanager.api.TaskService;
import taskmanager.api.WeatherForecast;

/**
 * Core implementation of the Smart Task Manager API.
 */
public class DefaultTaskManager implements TaskManager {

    private final TaskService taskService;
    private final SchedulePlanner planner;

    /**
     * Creates a manager with task service and planner dependencies.
     *
     * @param taskService task storage service
     * @param planner weather-aware schedule planner
     */
    public DefaultTaskManager(TaskService taskService, SchedulePlanner planner) {
        this.taskService = taskService;
        this.planner = planner;
    }

    /**
     * Adds a task through the task service.
     *
     * @param task the task to add
     * @return a Mono that completes when saved
     */
    @Override
    public Mono<Void> addTask(Task task) {
        return taskService.saveTask(task);
    }

    /**
     * Removes a task through the task service.
     *
     * @param taskId the task ID
     * @return a Mono that completes when removed
     */
    @Override
    public Mono<Void> removeTask(String taskId) {
        return taskService.deleteTask(taskId);
    }

    /**
     * Retrieves all tasks.
     *
     * @return a Flux of tasks
     */
    @Override
    public Flux<Task> getTasks() {
        return taskService.loadAllTasks();
    }

    /**
     * Fetches weather data. This implementation uses mock data for demonstration.
     *
     * @param location the location name
     * @return a Mono containing mock weather forecast data
     */
    @Override
    public Mono<WeatherForecast> fetchWeather(String location) {
        return Mono.just(new WeatherForecast(28.0, "Clear Skies", 40, false));
    }

    /**
     * Returns the schedule planner used by this manager.
     *
     * @return the schedule planner
     */
    @Override
    public SchedulePlanner getPlanner() {
        return this.planner;
    }
}
