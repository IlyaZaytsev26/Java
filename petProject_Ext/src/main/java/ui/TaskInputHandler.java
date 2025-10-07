package ui;

import enums.TaskStatus;
import utils.Checker;

import java.time.LocalDate;
import java.util.Scanner;

public class TaskInputHandler {
    private final Scanner scanner;

    public TaskInputHandler(Scanner scanner) {
        this.scanner = scanner;
    }

    public String getTitle() {
        System.out.print("Название: ");
        return scanner.nextLine().trim();
    }

    public String getDescription() {
        System.out.print("Описание: ");
        return scanner.nextLine().trim();
    }

    public LocalDate getDueDate() {
        System.out.print("Срок выполнения (dd.MM.yyyy): ");
        String dateStr = scanner.nextLine().trim();
        
        if (Checker.isValidDate(dateStr)) {
            return Checker.parseDate(dateStr);
        }
        
        System.out.println("Неверный формат даты. Используйте dd.MM.yyyy");
        return null;
    }

    public Long getId() {
        System.out.print("ID задачи: ");
        String idStr = scanner.nextLine().trim();
        
        try {
            return Long.parseLong(idStr);
        } catch (NumberFormatException e) {
            System.out.println("Неверный формат ID. Введите число.");
            return null;
        }
    }

    public TaskStatus getStatus() {
        System.out.print("Статус: ");
        String statusStr = scanner.nextLine().trim().toUpperCase();
        
        try {
            return TaskStatus.valueOf(statusStr);
        } catch (IllegalArgumentException e) {
            System.out.println("Неверный статус. Доступные: TODO, IN_PROGRESS, DONE");
            return null;
        }
    }

    public String getNewTitle() {
        System.out.print("Новое название (Enter для пропуска): ");
        String newTitle = scanner.nextLine().trim();
        return newTitle.isEmpty() ? null : newTitle;
    }

    public String getNewDescription() {
        System.out.print("Новое описание (Enter для пропуска): ");
        String newDescription = scanner.nextLine().trim();
        return newDescription.isEmpty() ? null : newDescription;
    }

    public LocalDate getNewDate() {
        System.out.print("Новый срок (dd.MM.yyyy, Enter для пропуска): ");
        String newDateStr = scanner.nextLine().trim();
        
        if (newDateStr.isEmpty()) {
            return null;
        }

        if (Checker.isValidDate(newDateStr)) {
            return Checker.parseDate(newDateStr);
        }

        System.out.println("Неверный формат даты. Срок не изменен.");
        return null;
    }

    public TaskStatus getNewStatus() {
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

    public String getConfirmation() {
        System.out.print("Вы уверены? (y/n): ");
        return scanner.nextLine().trim().toLowerCase();
    }

    public String getSortChoice() {
        System.out.print("Выберите тип сортировки (1-2): ");
        return scanner.nextLine().trim();
    }
}
