package taskmanager.api;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Defines asynchronous task storage operations using Reactor types.
 */
public interface TaskService {
    /**
     * Saves a task asynchronously.
     *
     * @param task the task to save
     * @return a Mono that completes when the task is saved
     */
    Mono<Void> saveTask(Task task);

    /**
     * Loads all saved tasks.
     *
     * @return a Flux containing all tasks
     */
    Flux<Task> loadAllTasks();

    /**
     * Finds a task by ID.
     *
     * @param id task ID as a string
     * @return a Mono containing the task if found
     */
    Mono<Task> findById(String id);

    /**
     * Deletes a task by ID.
     *
     * @param id task ID as a string
     * @return a Mono that completes when the task is removed
     */
    Mono<Void> deleteTask(String id);
}
