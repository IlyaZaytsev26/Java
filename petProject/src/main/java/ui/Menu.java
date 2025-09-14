package ui;

import java.util.Scanner;

public class Menu {
    private static final Scanner sc = new Scanner(System.in);
    
    public static void menu() {
        while (true) {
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

            try {
                int choose = Integer.parseInt(sc.nextLine());
                
                switch (choose) {
                    case 0:
                        showHelp();
                        break;
                    case 1:
                        App.addTask();
                        break;
                    case 2:
                        App.listTasks();
                        break;
                    case 3:
                        App.editTask();
                        break;
                    case 4:
                        App.deleteTask();
                        break;
                    case 5:
                        App.filterTasks();
                        break;
                    case 6:
                        App.sortTasks();
                        break;
                    case 7:
                        System.exit(0);
                        break;
                    default:
                        System.out.println("Неверный выбор. Выберите число от 0 до 7.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Неверный ввод. Введите число.");
            }
        }
    }

    private static void showHelp() {
        System.out.println("\n=== СПРАВКА ===");
        System.out.println("Программа для управления списком задач:");
        System.out.println("- Добавление новых задач");
        System.out.println("- Просмотр всех задач");
        System.out.println("- Редактирование существующих задач");
        System.out.println("- Удаление задач");
        System.out.println("- Фильтрация по статусу");
        System.out.println("- Сортировка по дате и статусу");
        System.out.println("\nСтатусы задач:");
        System.out.println("TODO - К выполнению");
        System.out.println("IN_PROGRESS - В работе");
        System.out.println("DONE - Выполнено");
    }
}
