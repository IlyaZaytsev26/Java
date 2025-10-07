package ui;

import model.Task;
import enums.TaskStatus;
import service.TaskService;
import repository.TaskRepository;
import exceptions.TaskException;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class CliApplication {
    private final TaskService taskService;
    private final TaskInputHandler inputHandler;
    private final TaskDisplayHandler displayHandler;
    private final TaskValidator validator;

    public CliApplication() {
        this.taskService = new TaskService(new TaskRepository());
        this.inputHandler = new TaskInputHandler(new Scanner(System.in));
        this.displayHandler = new TaskDisplayHandler();
        this.validator = new TaskValidator(taskService);
    }

    public void addTask() {
        displayHandler.showAddTaskHeader();

        String title = inputHandler.getTitle();
        String description = inputHandler.getDescription();
        LocalDate dueDate = inputHandler.getDueDate();

        if (dueDate == null) {
            return;
        }

        try {
            Task task = taskService.addTask(title, description, dueDate);
            displayHandler.showTaskAdded(task);
        } catch (TaskException e) {
            displayHandler.showError(e.getMessage());
        }
    }

    public void listTasks() {
        List<Task> tasks = taskService.getAllTasks();
        displayHandler.showAllTasks(tasks);
    }

    public void editTask() {
        displayHandler.showEditTaskHeader();

        Long id = inputHandler.getId();
        if (id == null) return;

        Optional<Task> taskOpt = validator.getTaskById(id);
        if (taskOpt.isEmpty()) {
            displayHandler.showTaskNotFound(id);
            return;
        }

        Task task = taskOpt.get();
        displayHandler.showCurrentTask(task);

        String newTitle = inputHandler.getNewTitle();
        String newDescription = inputHandler.getNewDescription();
        LocalDate newDate = inputHandler.getNewDate();
        TaskStatus newStatus = inputHandler.getNewStatus();

        try {
            Task updatedTask = taskService.updateTask(id, newTitle, newDescription, newDate, newStatus);
            displayHandler.showTaskUpdated(updatedTask);
        } catch (TaskException e) {
            displayHandler.showError(e.getMessage());
        }
    }

    public void deleteTask() {
        displayHandler.showDeleteTaskHeader();

        Long id = inputHandler.getId();
        if (id == null) return;

        Optional<Task> taskOpt = validator.getTaskById(id);
        if (taskOpt.isEmpty()) {
            displayHandler.showTaskNotFound(id);
            return;
        }

        Task task = taskOpt.get();
        displayHandler.showTaskForDeletion(task);

        String confirm = inputHandler.getConfirmation();
        if (validator.validateConfirmation(confirm)) {
            try {
                taskService.deleteTask(id);
                displayHandler.showTaskDeleted();
            } catch (TaskException e) {
                displayHandler.showError(e.getMessage());
            }
        } else {
            displayHandler.showDeletionCancelled();
        }
    }

    public void filterTasks() {
        displayHandler.showFilterTaskHeader();

        TaskStatus status = inputHandler.getStatus();
        if (status == null) return;

        try {
            List<Task> tasks = taskService.getTasksByStatus(status);
            displayHandler.showTasksByStatus(tasks, status);
        } catch (TaskException e) {
            displayHandler.showError(e.getMessage());
        }
    }

    public void sortTasks() {
        displayHandler.showSortTaskHeader();

        String choice = inputHandler.getSortChoice();
        if (!validator.validateSortChoice(choice)) {
            displayHandler.showInvalidChoice();
            return;
        }

        try {
            List<Task> tasks = validator.getSortedTasks(choice);
            displayHandler.showSortedTasks(tasks, choice);
        } catch (TaskException e) {
            displayHandler.showError(e.getMessage());
        }
    }

}
