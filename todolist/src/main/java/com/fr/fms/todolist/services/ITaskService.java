package com.fr.fms.todolist.services;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;

import com.fr.fms.todolist.models.Task;

public interface ITaskService {

    Page<Task> searchTasks(String keyword, int page, int number);

    void saveATask(Task task);

    Optional<Task> findTaskById(Long id);

    void deleteATask(Long id);

}
