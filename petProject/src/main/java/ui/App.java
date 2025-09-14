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

public class App {
    private static final TaskService taskService = new TaskService(new TaskRepository());

    public static void addTask() {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n=== ДОБАВЛЕНИЕ НОВОЙ ЗАДАЧИ ===");

        System.out.print("Название: ");
        String title = sc.nextLine().trim();

        System.out.print("Описание: ");
        String description = sc.nextLine().trim();

        System.out.print("Срок выполнения (dd.MM.yyyy): ");
        String dateStr = sc.nextLine().trim();

        try {
            if (!Checker.isValidDate(dateStr)) {
                System.out.println("Неверный формат даты. Используйте dd.MM.yyyy");
                return;
            }

            LocalDate dueDate = Checker.parseDate(dateStr);
            Task task = taskService.addTask(title, description, dueDate);
            System.out.println("Задача добавлена: " + task.getFormattedString());

        } catch (TaskException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    public static void listTasks() {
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

    public static void editTask() {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n=== РЕДАКТИРОВАНИЕ ЗАДАЧИ ===");

        System.out.print("ID задачи: ");
        String idStr = sc.nextLine().trim();

        try {
            Long id = Long.parseLong(idStr);
            Optional<Task> taskOpt = taskService.getTaskById(id);

            if (taskOpt.isEmpty()) {
                System.out.println("Задача с ID " + id + " не найдена.");
                return;
            }

            Task task = taskOpt.get();
            System.out.println("Текущая задача: " + task.getFormattedString());

            System.out.print("Новое название (Enter для пропуска): ");
            String newTitle = sc.nextLine().trim();
            if (newTitle.isEmpty()) newTitle = null;

            System.out.print("Новое описание (Enter для пропуска): ");
            String newDescription = sc.nextLine().trim();
            if (newDescription.isEmpty()) newDescription = null;

            System.out.print("Новый срок (dd.MM.yyyy, Enter для пропуска): ");
            String newDateStr = sc.nextLine().trim();
            LocalDate newDate = null;
            if (!newDateStr.isEmpty()) {
                if (!Checker.isValidDate(newDateStr)) {
                    System.out.println("Неверный формат даты. Срок не изменен.");
                    return;
                }
                newDate = Checker.parseDate(newDateStr);
            }

            System.out.print("Новый статус (TODO/IN_PROGRESS/DONE, Enter для пропуска): ");
            String statusStr = sc.nextLine().trim().toUpperCase();
            TaskStatus newStatus = null;
            if (!statusStr.isEmpty()) {
                try {
                    newStatus = TaskStatus.valueOf(statusStr);
                } catch (IllegalArgumentException e) {
                    System.out.println("Неверный статус. Статус не изменен.");
                    return;
                }
            }

            Task updatedTask = taskService.updateTask(id, newTitle, newDescription, newDate, newStatus);
            System.out.println("Задача обновлена: " + updatedTask.getFormattedString());

        } catch (NumberFormatException e) {
            System.out.println("Неверный формат ID. Введите число.");
        } catch (TaskException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    public static void deleteTask() {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n=== УДАЛЕНИЕ ЗАДАЧИ ===");

        System.out.print("ID задачи: ");
        String idStr = sc.nextLine().trim();

        try {
            Long id = Long.parseLong(idStr);
            Optional<Task> taskOpt = taskService.getTaskById(id);

            if (taskOpt.isEmpty()) {
                System.out.println("Задача с ID " + id + " не найдена.");
                return;
            }

            Task task = taskOpt.get();
            System.out.println("Задача для удаления: " + task.getFormattedString());
            System.out.print("Вы уверены? (y/n): ");

            String confirm = sc.nextLine().trim().toLowerCase();
            if ("y".equals(confirm) || "yes".equals(confirm)) {
                taskService.deleteTask(id);
                System.out.println("Задача удалена.");
            } else {
                System.out.println("Удаление отменено.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Неверный формат ID. Введите число.");
        } catch (TaskException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    public static void filterTasks() {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n=== ФИЛЬТРАЦИЯ ЗАДАЧ ===");
        System.out.println("Доступные статусы: TODO, IN_PROGRESS, DONE");

        System.out.print("Статус: ");
        String statusStr = sc.nextLine().trim().toUpperCase();

        try {
            TaskStatus status = TaskStatus.valueOf(statusStr);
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

        } catch (IllegalArgumentException e) {
            System.out.println("Неверный статус. Доступные: TODO, IN_PROGRESS, DONE");
        } catch (TaskException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    public static void sortTasks() {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n=== СОРТИРОВКА ЗАДАЧ ===");
        System.out.println("1. По сроку выполнения");
        System.out.println("2. По статусу");

        System.out.print("Выберите тип сортировки (1-2): ");
        String choice = sc.nextLine().trim();

        List<Task> tasks;
        switch (choice) {
            case "1" -> {
                tasks = taskService.sortTasksByDueDate();
                System.out.println("Задачи, отсортированные по сроку выполнения:");
            }
            case "2" -> {
                tasks = taskService.sortTasksByStatus();
                System.out.println("Задачи, отсортированные по статусу:");
            }
            default -> {
                System.out.println("Неверный выбор.");
                return;
            }
        }

        if (tasks.isEmpty()) {
            System.out.println("Список задач пуст.");
            return;
        }

        for (Task task : tasks) {
            System.out.println(task.getFormattedString());
        }
    }
}
