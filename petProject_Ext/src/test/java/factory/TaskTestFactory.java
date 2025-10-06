package factory;

import model.Task;
import enums.TaskStatus;

import java.time.LocalDate;

public class TaskTestFactory {

    public static Task createTask(String title, String description, LocalDate dueDate) {
        Task task = new Task(title, description, dueDate);
        task.setId(1L);
        return task;
    }

    public static Task createTaskWithStatus(String title, String description, LocalDate dueDate, TaskStatus status) {
        Task task = createTask(title, description, dueDate);
        task.setStatus(status);
        return task;
    }

    public static Task createTodoTask() {
        return createTaskWithStatus("Тестовая задача", "Описание тестовой задачи", 
            LocalDate.now().plusDays(1), TaskStatus.TODO);
    }

    public static Task createInProgressTask() {
        return createTaskWithStatus("Задача в работе", "Описание задачи в работе", 
            LocalDate.now().plusDays(2), TaskStatus.IN_PROGRESS);
    }

    public static Task createDoneTask() {
        return createTaskWithStatus("Выполненная задача", "Описание выполненной задачи", 
            LocalDate.now().plusDays(3), TaskStatus.DONE);
    }

    public static Task createTaskWithId(Long id, String title, String description, LocalDate dueDate) {
        Task task = new Task(title, description, dueDate);
        task.setId(id);
        return task;
    }
}
