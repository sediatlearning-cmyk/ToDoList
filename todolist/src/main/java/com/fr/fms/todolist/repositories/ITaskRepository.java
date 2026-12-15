package com.fr.fms.todolist.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fr.fms.todolist.models.Task;

public interface ITaskRepository extends JpaRepository<Task, Long>{

}
