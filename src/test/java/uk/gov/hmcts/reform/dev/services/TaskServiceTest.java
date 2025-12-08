package uk.gov.hmcts.reform.dev.services;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import uk.gov.hmcts.reform.dev.models.Task;
import uk.gov.hmcts.reform.dev.repository.TaskRepository;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.MockitoAnnotations.openMocks;

class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    public TaskServiceTest() {
        openMocks(this);
    }

    @Test
    void shouldCreateTask() {
        Task task = new Task(1, "title", "desc", false, null, LocalDateTime.now());

        when(taskRepository.save(task)).thenReturn(task);

        Task created = taskService.createTask(task);

        assertThat(created).isEqualTo(task);
        verify(taskRepository, times(1)).save(task);
    }

    @Test
    void shouldReturnAllTasks() {
        List<Task> tasks = Collections.emptyList();

        when(taskRepository.findAll()).thenReturn(tasks);

        List<Task> result = taskService.getAllTasks();

        assertThat(result).isEqualTo(tasks);
        verify(taskRepository, times(1)).findAll();
    }
}
