package org.productivity.repository;

import org.junit.jupiter.api.Test;
import org.productivity.model.Task;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.util.Assert;

//DataJpaTest cleans up after each test method
@DataJpaTest
public class TaskRepositoryTest {

    @Autowired
    private TaskRepository taskRepository;

    @Test
    void testRepoSaveAndFind() {
        Task task = new Task();
        task.setTitle("Test Task");
        Task saved = taskRepository.save(task);

        Assert.notNull(saved.getId(), "ID is null");
        Assert.notNull(taskRepository.findById(saved.getId()), "Unable to find task " + saved.getId());
    }
}
