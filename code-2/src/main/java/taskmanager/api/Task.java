package taskmanager.api;

/**
 * Represents a task managed by the Smart Task Manager.
 *
 * @param id unique task identifier
 * @param description short task description
 * @param isWeatherSensitive true if the task should be checked against weather conditions
 */
public record Task(int id, String description, boolean isWeatherSensitive) {}
