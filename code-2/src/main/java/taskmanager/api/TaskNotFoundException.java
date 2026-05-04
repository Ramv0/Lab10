package taskmanager.api;

/**
 * Thrown when a requested task cannot be found in storage.
 */
public class TaskNotFoundException extends Exception {
    /**
     * Creates a task-not-found exception with a meaningful message.
     *
     * @param message explanation of the missing task error
     */
    public TaskNotFoundException(String message) {
        super(message);
    }
}
