package tasktracker.service;

import tasktracker.factory.TaskFactory;
import tasktracker.model.Task;
import tasktracker.repository.TaskRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Service layer for task business logic.
 */
public class TaskService {
    private final TaskFactory factory;
    private final TaskRepository repo;

    private static final int TITLE_MAX_LENGTH = 100;
    private static final int TITLE_MIN_LENGTH = 3;
    private static final int DESCRIPTION_MAX_LENGTH = 1000;
    private static final int DESCRIPTION_MIN_LENGTH = 0;

    public TaskService(TaskFactory factory, TaskRepository repo) {
        this.factory = factory;
        this.repo = repo;
    }

    public Task createTask(String title, String description, LocalDateTime dueDate) {
        validateTitleInput(title);
        validateDescriptionInput(description);
        validateDueDate(dueDate);

        Task task = factory.createTask(title, description, dueDate);
        repo.addTask(task);
        return task;
    }

    public Optional<Task> getTask(UUID id) {
        return repo.findTaskById(id);
    }

    public List<Task> getAllTasks() {
        return repo.findAllTasks();
    }

    public boolean deleteTask(UUID id) {
        return repo.removeTask(id);
    }

    public boolean updateTask(UUID id, String newTitle, String newDescription,
            LocalDateTime newDueDate, Task.Status newStatus) {
        Optional<Task> maybeTask = repo.findTaskById(id);
        if (maybeTask.isEmpty()) {
            return false;
        }

        Task task = maybeTask.get();
        if (newTitle != null) {
            validateTitleInput(newTitle);
            task.setTitle(newTitle);
        }
        if (newDescription != null) {
            validateDescriptionInput(newDescription);
            task.setDescription(newDescription);
        }
        if (newDueDate != null) {
            validateDueDate(newDueDate);
            task.setDueDate(newDueDate);
        }
        if (newStatus != null) {
            task.setStatus(newStatus);
        }

        task.setUpdatedAt(LocalDateTime.now());
        return repo.updateTask(task);
    }

    public boolean postponeTask(UUID id, LocalDateTime newDueDate) {
        if (newDueDate == null) {
            return false;
        }

        Optional<Task> maybeTask = repo.findTaskById(id);
        if (maybeTask.isEmpty()) {
            return false;
        }

        validateDueDate(newDueDate);

        Task task = maybeTask.get();
        task.setDueDate(newDueDate);
        task.setUpdatedAt(LocalDateTime.now());
        return repo.updateTask(task);
    }

    private void validateTitleInput(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
        if (input.length() < TITLE_MIN_LENGTH || input.length() > TITLE_MAX_LENGTH) {
            throw new IllegalArgumentException("Title length must be between " + TITLE_MIN_LENGTH + " and " + TITLE_MAX_LENGTH);
        }
    }

    private void validateDescriptionInput(String input) {
        if (input == null) {
            return;
        }
        if (input.length() < DESCRIPTION_MIN_LENGTH || input.length() > DESCRIPTION_MAX_LENGTH) {
            throw new IllegalArgumentException("Description length must be between " + DESCRIPTION_MIN_LENGTH + " and " + DESCRIPTION_MAX_LENGTH);
        }
    }

    private void validateDueDate(LocalDateTime date) {
        if (date == null) {
            return;
        }
        if (!date.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("Due date must be in the future");
        }
    }
}
