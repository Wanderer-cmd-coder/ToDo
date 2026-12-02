package ru.netology.todo.service;

import org.springframework.stereotype.Service;
import ru.netology.todo.model.Task;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private final List<Task> tasks = new ArrayList<>();
    private long nextId = 1;

    public synchronized Task create(Task task) {
        Task newTask = new Task(
                nextId++,
                task.getTitle(),
                task.isCompleted(),
                LocalDate.now()
        );

        tasks.add(newTask);
        return newTask;
    }

    public synchronized List<Task> getAll() {
        return List.copyOf(tasks);
    }

    public synchronized Optional<Task> update(Long id, Task task) {
        for (Task existingTask : tasks) {
            if (existingTask.getId().equals(id)) {
                existingTask.setTitle(task.getTitle());
                existingTask.setCompleted(task.isCompleted());

                return Optional.of(existingTask);
            }
        }

        return Optional.empty();
    }

    public synchronized boolean delete(Long id) {
        return tasks.removeIf(task -> task.getId().equals(id));
    }
}
