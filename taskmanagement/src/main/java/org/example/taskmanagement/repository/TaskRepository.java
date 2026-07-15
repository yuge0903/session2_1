package org.example.taskmanagement.repository;

import org.example.taskmanagement.model.Task;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TaskRepository {

    private final List<Task> tasks = new ArrayList<>();

    public TaskRepository() {

        tasks.add(new Task(1, "Learn Spring Boot", "Study Spring Boot basics", "HIGH", 1));
        tasks.add(new Task(2, "Java OOP", "Practice inheritance", "MEDIUM", 2));
        tasks.add(new Task(3, "Database", "Learn PostgreSQL", "HIGH", 3));
        tasks.add(new Task(4, "REST API", "Build RESTful API", "HIGH", 1));
        tasks.add(new Task(5, "HTML", "Create homepage", "LOW", 2));
        tasks.add(new Task(6, "CSS", "Responsive design", "LOW", 3));
        tasks.add(new Task(7, "JavaScript", "DOM manipulation", "MEDIUM", 1));
        tasks.add(new Task(8, "Git", "Push project to GitHub", "HIGH", 2));
        tasks.add(new Task(9, "JUnit", "Write unit tests", "MEDIUM", 3));
        tasks.add(new Task(10, "Docker", "Containerize application", "HIGH", 1));
    }

    public List<Task> findAll() {
        return tasks;
    }

    public Task save(Task task) {
        tasks.add(task);
        return task;
    }
}