package service;

import model.Task;
import enums.TaskStatus;
import repository.TaskRepository;
import exceptions.TaskException;
import utils.Checker;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class TaskService {
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Task addTask(String title, String description, LocalDate dueDate) {
        if (!Checker.isNotEmpty(title)) {
            throw new TaskException("Название задачи не может быть пустым");
        }
        if (!Checker.isNotEmpty(description)) {
            throw new TaskException("Описание задачи не может быть пустым");
        }
        if (dueDate == null) {
            throw new TaskException("Срок выполнения не может быть пустым");
        }
        if (dueDate.isBefore(LocalDate.now())) {
            throw new TaskException("Срок выполнения не может быть в прошлом");
        }

        Task task = new Task(title.trim(), description.trim(), dueDate);
        return taskRepository.save(task);
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public Optional<Task> getTaskById(Long id) {
        if (id == null) {
            throw new TaskException("ID задачи не может быть пустым");
        }
        return taskRepository.findById(id);
    }

    public Task updateTask(Long id, String title, String description, LocalDate dueDate, TaskStatus status) {
        if (id == null) {
            throw new TaskException("ID задачи не может быть пустым");
        }

        Task existingTask = taskRepository.findById(id)
            .orElseThrow(() -> new TaskException("Задача с ID " + id + " не найдена"));

        if (Checker.isNotEmpty(title)) {
            existingTask.setTitle(title.trim());
        }
        if (Checker.isNotEmpty(description)) {
            existingTask.setDescription(description.trim());
        }
        if (dueDate != null) {
            if (dueDate.isBefore(LocalDate.now())) {
                throw new TaskException("Срок выполнения не может быть в прошлом");
            }
            existingTask.setDueDate(dueDate);
        }
        if (status != null) {
            existingTask.setStatus(status);
        }

        return taskRepository.save(existingTask);
    }

    public boolean deleteTask(Long id) {
        if (id == null) {
            throw new TaskException("ID задачи не может быть пустым");
        }

        if (!taskRepository.existsById(id)) {
            throw new TaskException("Задача с ID " + id + " не найдена");
        }

        return taskRepository.deleteById(id);
    }

    public List<Task> getTasksByStatus(TaskStatus status) {
        if (status == null) {
            throw new TaskException("Статус не может быть пустым");
        }
        return taskRepository.findByStatus(status);
    }

    public List<Task> sortTasksByDueDate() {
        return taskRepository.findAll().stream()
            .sorted(Comparator.comparing(Task::getDueDate))
            .toList();
    }

    public List<Task> sortTasksByStatus() {
        return taskRepository.findAll().stream()
            .sorted(Comparator.comparing(Task::getStatus))
            .toList();
    }

    public long getTaskCount() {
        return taskRepository.count();
    }
}
