package tasktracker.factory;

import tasktracker.model.Task;
import java.time.LocalDateTime;
import java.util.UUID;

public class TaskFactory {

    public TaskFactory(){}

    public Task createTask(Task task, String title, String description, LocalDateTime date) {

        //validate input before creating an object

        task.setId(UUID.randomUUID());
        task.setTitle(title);
        task.setDescription(description);
        task.setDueDate(date);
        task.setCreatedAt(LocalDateTime.now());
        task.setUpdatedAt(LocalDateTime.now());
        task.setStatus(Task.Status.PENDING);

        return task;
    }
}