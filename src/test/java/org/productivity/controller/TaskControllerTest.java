package org.productivity.controller;

import org.junit.jupiter.api.Test;
import org.productivity.model.Task;
import org.productivity.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TaskController.class)
public class TaskControllerTest {
    private String TASK_NAME = "Test Task";
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TaskRepository taskRepository;

    @Test
    void testGetTask() throws Exception {
        Task task = new Task();
        task.setId(1L);
        task.setTitle(this.TASK_NAME);

        given(taskRepository.findById(1L)).willReturn(Optional.of(task));

        mockMvc.perform(
                get("/api/tasks/1")
        )
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.title").value(this.TASK_NAME));
    }
}
