package com.massam.task_tracker.service;

import com.massam.task_tracker.dto.TaskCreateRequest;
import com.massam.task_tracker.model.Priority;
import com.massam.task_tracker.model.Task;
import com.massam.task_tracker.model.TaskStatus;
import com.massam.task_tracker.repository.TaskRepository;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class TaskServiceTest {

    @Test
    void create_defaults_status_to_todo() {
        TaskRepository repo = mock(TaskRepository.class);

        // When save is called, return the same object back (like a simple stub)
        when(repo.save(any(Task.class))).thenAnswer(inv -> inv.getArgument(0));

        TaskService service = new TaskService(repo);

        TaskCreateRequest req = new TaskCreateRequest();
        req.setTitle("Test title");
        req.setDescription("Test desc");
        req.setPriority(Priority.HIGH);

        Task created = service.create(req);

        ArgumentCaptor<Task> captor = ArgumentCaptor.forClass(Task.class);
        verify(repo).save(captor.capture());

        Task saved = captor.getValue();
        assertThat(saved.getTitle()).isEqualTo("Test title");
        assertThat(saved.getPriority()).isEqualTo(Priority.HIGH);
        assertThat(saved.getStatus()).isEqualTo(TaskStatus.TODO);

        // Also confirm the returned object has TODO
        assertThat(created.getStatus()).isEqualTo(TaskStatus.TODO);
    }
}
