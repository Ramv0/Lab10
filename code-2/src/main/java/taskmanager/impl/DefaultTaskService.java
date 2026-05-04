package taskmanager.impl;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import taskmanager.api.Task;
import taskmanager.api.TaskService;

/**
 * Thread-safe in-memory implementation of TaskService.
 */
public class DefaultTaskService implements TaskService {

    private final Map<Integer, Task> taskStorage = new ConcurrentHashMap<>();

    /**
     * Saves a task in memory using the task ID as the key.
     *
     * @param task the task to save
     * @return a Mono that completes after saving
     */
    @Override
    public Mono<Void> saveTask(Task task) {
        return Mono.fromRunnable(() -> taskStorage.put(task.id(), task));
    }

    /**
     * Loads all tasks from memory.
     *
     * @return a Flux of saved tasks
     */
    @Override
    public Flux<Task> loadAllTasks() {
        return Flux.fromIterable(taskStorage.values());
    }

    /**
     * Finds a task by its string ID.
     *
     * @param id task ID
     * @return a Mono containing the task if found
     */
    @Override
    public Mono<Task> findById(String id) {
        return Mono.justOrEmpty(taskStorage.get(Integer.parseInt(id)));
    }

    /**
     * Deletes a task by its string ID.
     *
     * @param id task ID
     * @return a Mono that completes after deletion
     */
    @Override
    public Mono<Void> deleteTask(String id) {
        return Mono.fromRunnable(() -> taskStorage.remove(Integer.parseInt(id)));
    }
}
