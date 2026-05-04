package taskmanager.api;

/**
 * Represents a scheduling recommendation for a task.
 *
 * @param taskId ID of the related task
 * @param message user-facing recommendation message
 * @param shouldReschedule true if the task should be moved to another time
 * @param recommendedAction suggested action for the user
 */
public record ScheduleRecommendation(
        String taskId,
        String message,
        boolean shouldReschedule,
        String recommendedAction
) {}
