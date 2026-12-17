package com.fr.fms.todolist.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import java.util.Optional;

import com.fr.fms.todolist.models.Task;
import com.fr.fms.todolist.repositories.ITaskRepository;

@Service
public class TaskServiceImpl implements ITaskService {

    private final ITaskRepository taskRepository;

    public TaskServiceImpl(ITaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public Page<Task> searchTasks(String keyword, int page, int size) {
        return taskRepository.findByNameContains(keyword, PageRequest.of(page, size));
    }

    @Override
    public void saveATask(Task task) {
        taskRepository.save(task);
    }

    @Override
    public Optional<Task> findTaskById(Long id) {
        return taskRepository.findById(id);
    }

    @Override
    public void deleteATask(Long id) {
       taskRepository.deleteById(id);
    }
}
