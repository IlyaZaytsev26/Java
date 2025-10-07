package ui;

import enums.TaskStatus;
import model.Task;
import service.TaskService;
import exceptions.TaskException;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class TaskValidator {
    private final TaskService taskService;

    public TaskValidator(TaskService taskService) {
        this.taskService = taskService;
    }

    public boolean validateTaskExists(Long id) {
        if (id == null) {
            return false;
        }
        return taskService.getTaskById(id).isPresent();
    }

    public Optional<Task> getTaskById(Long id) {
        if (id == null) {
            return Optional.empty();
        }
        return taskService.getTaskById(id);
    }

    public boolean validateDateInput(LocalDate dueDate) {
        return dueDate != null && !dueDate.isBefore(LocalDate.now());
    }

    public boolean validateStatusInput(TaskStatus status) {
        return status != null;
    }

    public boolean validateSortChoice(String choice) {
        return "1".equals(choice) || "2".equals(choice);
    }

    public boolean validateConfirmation(String confirm) {
        return "y".equals(confirm) || "yes".equals(confirm);
    }

    public List<Task> getSortedTasks(String choice) throws TaskException {
        if (!validateSortChoice(choice)) {
            throw new TaskException("Неверный выбор сортировки");
        }
        
        return "1".equals(choice) 
            ? taskService.sortTasksByDueDate() 
            : taskService.sortTasksByStatus();
    }
}
