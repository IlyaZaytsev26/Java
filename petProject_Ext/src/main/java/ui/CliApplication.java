package ui;

import model.Task;
import enums.TaskStatus;
import service.TaskService;
import repository.TaskRepository;
import utils.Checker;
import exceptions.TaskException;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class CliApplication {
    private final TaskService taskService;
    private final Scanner scanner;

    public CliApplication() {
        this.taskService = new TaskService(new TaskRepository());
        this.scanner = new Scanner(System.in);
    }

    public void addTask() {
        System.out.println("\n=== ДОБАВЛЕНИЕ НОВОЙ ЗАДАЧИ ===");

        System.out.print("Название: ");
        String title = scanner.nextLine().trim();

        System.out.print("Описание: ");
        String description = scanner.nextLine().trim();

        System.out.print("Срок выполнения (dd.MM.yyyy): ");
        String dateStr = scanner.nextLine().trim();

        if (!Checker.isValidDate(dateStr)) {
            System.out.println("Неверный формат даты. Используйте dd.MM.yyyy");
            return;
        }

        try {
            LocalDate dueDate = Checker.parseDate(dateStr);
            Task task = taskService.addTask(title, description, dueDate);
            System.out.println("Задача добавлена: " + task.getFormattedString());
        } catch (TaskException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    public void listTasks() {
        List<Task> tasks = taskService.getAllTasks();

        System.out.println("\n=== СПИСОК ВСЕХ ЗАДАЧ ===");

        if (tasks.isEmpty()) {
            System.out.println("Список задач пуст.");
            return;
        }

        for (Task task : tasks) {
            System.out.println(task.getFormattedString());
        }
        System.out.println("Всего задач: " + tasks.size());
    }

    public void editTask() {
        System.out.println("\n=== РЕДАКТИРОВАНИЕ ЗАДАЧИ ===");

        System.out.print("ID задачи: ");
        String idStr = scanner.nextLine().trim();

        Long id = parseId(idStr);
        if (id == null) return;

        Optional<Task> taskOpt = taskService.getTaskById(id);
        if (taskOpt.isEmpty()) {
            System.out.println("Задача с ID " + id + " не найдена.");
            return;
        }

        Task task = taskOpt.get();
        System.out.println("Текущая задача: " + task.getFormattedString());

        String newTitle = getNewTitle();
        String newDescription = getNewDescription();
        LocalDate newDate = getNewDate();
        TaskStatus newStatus = getNewStatus();

        try {
            Task updatedTask = taskService.updateTask(id, newTitle, newDescription, newDate, newStatus);
            System.out.println("Задача обновлена: " + updatedTask.getFormattedString());
        } catch (TaskException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    public void deleteTask() {
        System.out.println("\n=== УДАЛЕНИЕ ЗАДАЧИ ===");

        System.out.print("ID задачи: ");
        String idStr = scanner.nextLine().trim();

        Long id = parseId(idStr);
        if (id == null) return;

        Optional<Task> taskOpt = taskService.getTaskById(id);
        if (taskOpt.isEmpty()) {
            System.out.println("Задача с ID " + id + " не найдена.");
            return;
        }

        Task task = taskOpt.get();
        System.out.println("Задача для удаления: " + task.getFormattedString());
        System.out.print("Вы уверены? (y/n): ");

        String confirm = scanner.nextLine().trim().toLowerCase();
        if ("y".equals(confirm) || "yes".equals(confirm)) {
            try {
                taskService.deleteTask(id);
                System.out.println("Задача удалена.");
            } catch (TaskException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        } else {
            System.out.println("Удаление отменено.");
        }
    }

    public void filterTasks() {
        System.out.println("\n=== ФИЛЬТРАЦИЯ ЗАДАЧ ===");
        System.out.println("Доступные статусы: TODO, IN_PROGRESS, DONE");

        System.out.print("Статус: ");
        String statusStr = scanner.nextLine().trim().toUpperCase();

        TaskStatus status = parseStatus(statusStr);
        if (status == null) return;

        try {
            List<Task> tasks = taskService.getTasksByStatus(status);

            if (tasks.isEmpty()) {
                System.out.println("Задач со статусом '" + status.getValue() + "' не найдено.");
                return;
            }

            System.out.println("Задачи со статусом '" + status.getValue() + "':");
            for (Task task : tasks) {
                System.out.println(task.getFormattedString());
            }
            System.out.println("Найдено задач: " + tasks.size());
        } catch (TaskException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    public void sortTasks() {
        System.out.println("\n=== СОРТИРОВКА ЗАДАЧ ===");
        System.out.println("1. По сроку выполнения");
        System.out.println("2. По статусу");

        System.out.print("Выберите тип сортировки (1-2): ");
        String choice = scanner.nextLine().trim();

        List<Task> tasks = getSortedTasks(choice);
        if (tasks == null) return;

        if (tasks.isEmpty()) {
            System.out.println("Список задач пуст.");
            return;
        }

        for (Task task : tasks) {
            System.out.println(task.getFormattedString());
        }
    }

    private Long parseId(String idStr) {
        try {
            return Long.parseLong(idStr);
        } catch (NumberFormatException e) {
            System.out.println("Неверный формат ID. Введите число.");
            return null;
        }
    }

    private TaskStatus parseStatus(String statusStr) {
        try {
            return TaskStatus.valueOf(statusStr);
        } catch (IllegalArgumentException e) {
            System.out.println("Неверный статус. Доступные: TODO, IN_PROGRESS, DONE");
            return null;
        }
    }

    private String getNewTitle() {
        System.out.print("Новое название (Enter для пропуска): ");
        String newTitle = scanner.nextLine().trim();
        return newTitle.isEmpty() ? null : newTitle;
    }

    private String getNewDescription() {
        System.out.print("Новое описание (Enter для пропуска): ");
        String newDescription = scanner.nextLine().trim();
        return newDescription.isEmpty() ? null : newDescription;
    }

    private LocalDate getNewDate() {
        System.out.print("Новый срок (dd.MM.yyyy, Enter для пропуска): ");
        String newDateStr = scanner.nextLine().trim();
        
        if (newDateStr.isEmpty()) {
            return null;
        }

        if (!Checker.isValidDate(newDateStr)) {
            System.out.println("Неверный формат даты. Срок не изменен.");
            return null;
        }

        return Checker.parseDate(newDateStr);
    }

    private TaskStatus getNewStatus() {
        System.out.print("Новый статус (TODO/IN_PROGRESS/DONE, Enter для пропуска): ");
        String statusStr = scanner.nextLine().trim().toUpperCase();
        
        if (statusStr.isEmpty()) {
            return null;
        }

        try {
            return TaskStatus.valueOf(statusStr);
        } catch (IllegalArgumentException e) {
            System.out.println("Неверный статус. Статус не изменен.");
            return null;
        }
    }

    private List<Task> getSortedTasks(String choice) {
        switch (choice) {
            case "1":
                System.out.println("Задачи, отсортированные по сроку выполнения:");
                return taskService.sortTasksByDueDate();
            case "2":
                System.out.println("Задачи, отсортированные по статусу:");
                return taskService.sortTasksByStatus();
            default:
                System.out.println("Неверный выбор.");
                return null;
        }
    }
}
