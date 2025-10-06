package service;

import model.Task;
import enums.TaskStatus;
import repository.TaskRepository;
import exceptions.TaskException;
import factory.TaskTestFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    private TaskService taskService;

    @BeforeEach
    void setUp() {
        taskService = new TaskService(taskRepository);
    }

    @org.junit.Test
    public void addTask_ValidData_ShouldReturnTask() {
        // Given
        String title = "Тестовая задача";
        String description = "Описание тестовой задачи";
        LocalDate dueDate = LocalDate.now().plusDays(1);
        Task expectedTask = TaskTestFactory.createTask(title, description, dueDate);

        when(taskRepository.save(any(Task.class))).thenReturn(expectedTask);

        // When
        Task result = taskService.addTask(title, description, dueDate);

        // Then
        assertNotNull(result);
        assertEquals(title, result.getTitle());
        assertEquals(description, result.getDescription());
        assertEquals(dueDate, result.getDueDate());
        assertEquals(TaskStatus.TODO, result.getStatus());
        verify(taskRepository).save(any(Task.class));
    }

    @Test
    void addTask_EmptyTitle_ShouldThrowException() {
        // Given
        String title = "";
        String description = "Описание";
        LocalDate dueDate = LocalDate.now().plusDays(1);

        // When & Then
        TaskException exception = assertThrows(
            TaskException.class,
            () -> taskService.addTask(title, description, dueDate)
        );
        assertEquals("Название задачи не может быть пустым", exception.getMessage());
        verify(taskRepository, never()).save(any(Task.class));
    }

    @Test
    void addTask_EmptyDescription_ShouldThrowException() {
        // Given
        String title = "Задача";
        String description = "";
        LocalDate dueDate = LocalDate.now().plusDays(1);

        // When & Then
        TaskException exception = assertThrows(
            TaskException.class,
            () -> taskService.addTask(title, description, dueDate)
        );
        assertEquals("Описание задачи не может быть пустым", exception.getMessage());
        verify(taskRepository, never()).save(any(Task.class));
    }

    @Test
    void addTask_PastDueDate_ShouldThrowException() {
        // Given
        String title = "Задача";
        String description = "Описание";
        LocalDate pastDate = LocalDate.now().minusDays(1);

        // When & Then
        TaskException exception = assertThrows(
            TaskException.class,
            () -> taskService.addTask(title, description, pastDate)
        );
        assertEquals("Срок выполнения не может быть в прошлом", exception.getMessage());
        verify(taskRepository, never()).save(any(Task.class));
    }

    @Test
    void getAllTasks_ShouldReturnAllTasks() {
        // Given
        Task task1 = TaskTestFactory.createTaskWithId(1L, "Задача 1", "Описание 1", LocalDate.now().plusDays(1));
        Task task2 = TaskTestFactory.createTaskWithId(2L, "Задача 2", "Описание 2", LocalDate.now().plusDays(2));
        List<Task> expectedTasks = List.of(task1, task2);

        when(taskRepository.findAll()).thenReturn(expectedTasks);

        // When
        List<Task> result = taskService.getAllTasks();

        // Then
        assertEquals(2, result.size());
        assertEquals(expectedTasks, result);
        verify(taskRepository).findAll();
    }

    @Test
    void getTaskById_ExistingId_ShouldReturnTask() {
        // Given
        Long taskId = 1L;
        Task expectedTask = TaskTestFactory.createTaskWithId(taskId, "Задача", "Описание", LocalDate.now().plusDays(1));

        when(taskRepository.findById(taskId)).thenReturn(Optional.of(expectedTask));

        // When
        Optional<Task> result = taskService.getTaskById(taskId);

        // Then
        assertTrue(result.isPresent());
        assertEquals(expectedTask, result.get());
        verify(taskRepository).findById(taskId);
    }

    @Test
    void getTaskById_NonExistingId_ShouldReturnEmpty() {
        // Given
        Long taskId = 999L;

        when(taskRepository.findById(taskId)).thenReturn(Optional.empty());

        // When
        Optional<Task> result = taskService.getTaskById(taskId);

        // Then
        assertTrue(result.isEmpty());
        verify(taskRepository).findById(taskId);
    }

    @Test
    void updateTask_ValidData_ShouldUpdateTask() {
        // Given
        Long taskId = 1L;
        Task existingTask = TaskTestFactory.createTaskWithId(taskId, "Старое название", "Старое описание", LocalDate.now().plusDays(1));
        existingTask.setStatus(TaskStatus.TODO);

        String newTitle = "Новое название";
        String newDescription = "Новое описание";
        LocalDate newDueDate = LocalDate.now().plusDays(2);
        TaskStatus newStatus = TaskStatus.IN_PROGRESS;

        when(taskRepository.findById(taskId)).thenReturn(Optional.of(existingTask));
        when(taskRepository.save(any(Task.class))).thenReturn(existingTask);

        // When
        Task result = taskService.updateTask(taskId, newTitle, newDescription, newDueDate, newStatus);

        // Then
        assertEquals(newTitle, result.getTitle());
        assertEquals(newDescription, result.getDescription());
        assertEquals(newDueDate, result.getDueDate());
        assertEquals(newStatus, result.getStatus());
        verify(taskRepository).findById(taskId);
        verify(taskRepository).save(existingTask);
    }

    @Test
    void updateTask_NonExistingId_ShouldThrowException() {
        // Given
        Long taskId = 999L;

        when(taskRepository.findById(taskId)).thenReturn(Optional.empty());

        // When & Then
        TaskException exception = assertThrows(
            TaskException.class,
            () -> taskService.updateTask(taskId, "Новое название", null, null, null)
        );
        assertEquals("Задача с ID " + taskId + " не найдена", exception.getMessage());
        verify(taskRepository).findById(taskId);
        verify(taskRepository, never()).save(any(Task.class));
    }

    @Test
    void deleteTask_ExistingId_ShouldDeleteTask() {
        // Given
        Long taskId = 1L;

        when(taskRepository.existsById(taskId)).thenReturn(true);
        when(taskRepository.deleteById(taskId)).thenReturn(true);

        // When
        boolean result = taskService.deleteTask(taskId);

        // Then
        assertTrue(result);
        verify(taskRepository).existsById(taskId);
        verify(taskRepository).deleteById(taskId);
    }

    @Test
    void deleteTask_NonExistingId_ShouldThrowException() {
        // Given
        Long taskId = 999L;

        when(taskRepository.existsById(taskId)).thenReturn(false);

        // When & Then
        TaskException exception = assertThrows(
            TaskException.class,
            () -> taskService.deleteTask(taskId)
        );
        assertEquals("Задача с ID " + taskId + " не найдена", exception.getMessage());
        verify(taskRepository).existsById(taskId);
        verify(taskRepository, never()).deleteById(any());
    }

    @Test
    void getTasksByStatus_ValidStatus_ShouldReturnTasks() {
        // Given
        TaskStatus status = TaskStatus.IN_PROGRESS;
        Task task1 = TaskTestFactory.createTaskWithId(1L, "Задача 1", "Описание 1", LocalDate.now().plusDays(1));
        task1.setStatus(status);
        Task task2 = TaskTestFactory.createTaskWithId(2L, "Задача 2", "Описание 2", LocalDate.now().plusDays(2));
        task2.setStatus(status);
        List<Task> expectedTasks = List.of(task1, task2);

        when(taskRepository.findByStatus(status)).thenReturn(expectedTasks);

        // When
        List<Task> result = taskService.getTasksByStatus(status);

        // Then
        assertEquals(2, result.size());
        assertEquals(expectedTasks, result);
        verify(taskRepository).findByStatus(status);
    }

    @Test
    void getTasksByStatus_NullStatus_ShouldThrowException() {
        // When & Then
        TaskException exception = assertThrows(
            TaskException.class,
            () -> taskService.getTasksByStatus(null)
        );
        assertEquals("Статус не может быть пустым", exception.getMessage());
        verify(taskRepository, never()).findByStatus(any());
    }

    @Test
    void getTaskCount_ShouldReturnCount() {
        // Given
        long expectedCount = 5L;

        when(taskRepository.count()).thenReturn(expectedCount);

        // When
        long result = taskService.getTaskCount();

        // Then
        assertEquals(expectedCount, result);
        verify(taskRepository).count();
    }
}
