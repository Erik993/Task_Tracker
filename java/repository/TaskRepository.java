package tasktracker.repository;

import tasktracker.model.Task;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * In-memory repository for storing and retrieving tasks.
 * This class is responsible only for storage operations.
 */
public class TaskRepository {
    private final List<Task> tasks = new ArrayList<>();

    public void addTask(Task task) {
        tasks.add(task);
    }

    public boolean removeTask(UUID id) {
        return tasks.removeIf(t -> t.getId().equals(id));
    }

    public List<Task> findAllTasks() {
        return List.copyOf(tasks);
    }

    public Optional<Task> findTaskById(UUID id) {
        for (Task task : tasks) {
            if (task.getId().equals(id)) {
                return Optional.of(task);
            }
        }
        return Optional.empty();
    }

    public boolean updateTask(Task updatedTask) {
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId().equals(updatedTask.getId())) {
                tasks.set(i, updatedTask);
                return true;
            }
        }
        return false;
    }
}