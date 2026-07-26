package java.factory;
import java.model.Task;
import java.time.LocalDateTime;
import java.util.UUID;

public class TaskFactory {
    public Task createTask(String title, String description) {
        Task task = new Task();
        task.setId(UUID.randomUUID());
        task.setTitle(title);
        task.setDescription(description);
        task.setDueDate(null);
        task.setCreatedAt(LocalDateTime.now());
        task.setUpdatedAt(LocalDateTime.now());
        task.setStatus(Task.Status.PENDING);

        return task;
    }
}