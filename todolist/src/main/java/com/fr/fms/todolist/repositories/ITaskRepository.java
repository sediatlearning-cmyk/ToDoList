package com.fr.fms.todolist.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import com.fr.fms.todolist.models.Task;

public interface ITaskRepository extends JpaRepository<Task, Long>{

    Page<Task> findByNameContains(String keyword, PageRequest of);

}
