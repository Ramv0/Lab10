package taskmanager.api;

/**
 * Thrown when a task has invalid data such as an empty description or duplicate ID.
 */
public class InvalidTaskException extends Exception {
    /**
     * Creates an invalid task exception with a meaningful message.
     *
     * @param message explanation of the validation error
     */
    public InvalidTaskException(String message) {
        super(message);
    }
}
