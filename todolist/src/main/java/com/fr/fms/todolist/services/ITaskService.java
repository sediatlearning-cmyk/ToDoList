package com.fr.fms.todolist.services;

import java.util.List;

import org.springframework.data.domain.Page;

import com.fr.fms.todolist.models.Task;

public interface ITaskService {

    Page<Task> searchTasks(String keyword, int page, int number);

    void saveATask(Task task);

    void deleteATask(Long id);

}
