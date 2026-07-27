
package tasktracker.storage;

import tasktracker.model.Task;

import java.util.List;

public interface TaskStorage {
    List<Task> loadTasks();
    void saveTasks(List<Task> tasks);
}