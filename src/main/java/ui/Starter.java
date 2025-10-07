package ui;

import java.util.Scanner;
import java.util.function.Consumer;
import java.util.Map;

public class Starter {
    private final CliApplication app;
    private final Scanner scanner;
    private final Map<Integer, Consumer<Void>> menuActions;

    public Starter() {
        this.app = new CliApplication();
        this.scanner = new Scanner(System.in);
        this.menuActions = createMenuActions();
    }

    public void start() {
        try {
            while (true) {
                showMenu();
                int choice = getMenuChoice();
                
                if (choice == 7) {
                    System.exit(0);
                }
                
                executeChoice(choice);
            }
        } catch (Exception e) {
            System.err.println("Произошла критическая ошибка: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }

    private void showMenu() {
        System.out.println("\n=== TODO APP ===");
        System.out.println("0 - HELP");
        System.out.println("1 - ADD TASK");
        System.out.println("2 - LIST TASKS");
        System.out.println("3 - EDIT TASK");
        System.out.println("4 - DELETE TASK");
        System.out.println("5 - FILTER TASKS");
        System.out.println("6 - SORT TASKS");
        System.out.println("7 - EXIT");
        System.out.print("Ваш выбор: ");
    }

    private int getMenuChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Неверный ввод. Введите число.");
            return -1;
        }
    }

    private void executeChoice(int choice) {
        if (choice == -1) {
            return;
        }
        
        menuActions.getOrDefault(choice, this::handleInvalidChoice).accept(null);
    }
    
    private Map<Integer, Consumer<Void>> createMenuActions() {
        return Map.of(
            0, v -> showHelp(),
            1, v -> app.addTask(),
            2, v -> app.listTasks(),
            3, v -> app.editTask(),
            4, v -> app.deleteTask(),
            5, v -> app.filterTasks(),
            6, v -> app.sortTasks()
        );
    }
    
    private void handleInvalidChoice(Void v) {
        System.out.println("Неверный выбор. Выберите число от 0 до 7.");
    }

    private void showHelp() {
        System.out.println("""
            
            === СПРАВКА ===
            Программа для управления списком задач:
            - Добавление новых задач
            - Просмотр всех задач
            - Редактирование существующих задач
            - Удаление задач
            - Фильтрация по статусу
            - Сортировка по дате и статусу
            
            Статусы задач:
            TODO - К выполнению
            IN_PROGRESS - В работе
            DONE - Выполнено
            """);
    }
}
