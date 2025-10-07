package ui;

import model.Task;
import enums.TaskStatus;

import java.util.List;

public class TaskDisplayHandler {

    public void showAddTaskHeader() {
        System.out.println("\n=== ДОБАВЛЕНИЕ НОВОЙ ЗАДАЧИ ===");
    }

    public void showEditTaskHeader() {
        System.out.println("\n=== РЕДАКТИРОВАНИЕ ЗАДАЧИ ===");
    }

    public void showDeleteTaskHeader() {
        System.out.println("\n=== УДАЛЕНИЕ ЗАДАЧИ ===");
    }

    public void showFilterTaskHeader() {
        System.out.println("\n=== ФИЛЬТРАЦИЯ ЗАДАЧ ===");
        System.out.println("Доступные статусы: TODO, IN_PROGRESS, DONE");
    }

    public void showSortTaskHeader() {
        System.out.println("\n=== СОРТИРОВКА ЗАДАЧ ===");
        System.out.println("1. По сроку выполнения");
        System.out.println("2. По статусу");
    }

    public void showAllTasks(List<Task> tasks) {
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

    public void showTaskAdded(Task task) {
        System.out.println("Задача добавлена: " + task.getFormattedString());
    }

    public void showTaskUpdated(Task task) {
        System.out.println("Задача обновлена: " + task.getFormattedString());
    }

    public void showTaskDeleted() {
        System.out.println("Задача удалена.");
    }

    public void showDeletionCancelled() {
        System.out.println("Удаление отменено.");
    }

    public void showTaskNotFound(Long id) {
        System.out.println("Задача с ID " + id + " не найдена.");
    }

    public void showCurrentTask(Task task) {
        System.out.println("Текущая задача: " + task.getFormattedString());
    }

    public void showTaskForDeletion(Task task) {
        System.out.println("Задача для удаления: " + task.getFormattedString());
    }

    public void showTasksByStatus(List<Task> tasks, TaskStatus status) {
        if (tasks.isEmpty()) {
            System.out.println("Задач со статусом '" + status.getValue() + "' не найдено.");
            return;
        }

        System.out.println("Задачи со статусом '" + status.getValue() + "':");
        for (Task task : tasks) {
            System.out.println(task.getFormattedString());
        }
        System.out.println("Найдено задач: " + tasks.size());
    }

    public void showSortedTasks(List<Task> tasks, String sortType) {
        if (tasks.isEmpty()) {
            System.out.println("Список задач пуст.");
            return;
        }

        for (Task task : tasks) {
            System.out.println(task.getFormattedString());
        }
    }

    public void showTasksSortedByDueDate() {
        System.out.println("Задачи, отсортированные по сроку выполнения:");
    }

    public void showTasksSortedByStatus() {
        System.out.println("Задачи, отсортированные по статусу:");
    }

    public void showError(String message) {
        System.out.println("Ошибка: " + message);
    }

    public void showInvalidChoice() {
        System.out.println("Неверный выбор.");
    }
}
