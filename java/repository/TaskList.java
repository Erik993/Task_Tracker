package java.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.model.Task;

public class TaskList {
    public final List<Task> tasks = new ArrayList<>();

    public void addTask(Task task) {
        tasks.add(task);
    }

    public void removeTask(Task task) {
        tasks.remove(task);
    }

    public List<Task> findAllTasks() {
        return tasks;
    }

    public Optional<Task> findTaskById(UUID id) {
        //loop the Tasks for find the matchind id
        for (Task task : tasks) {
            if (task.getId().equals((id))) {
                //matching id is found
                return Optional.of(task);
            }
        }
        //return null is no task is found
        return Optional.empty();
    }

    public void update(Task task) {
        
    }

}