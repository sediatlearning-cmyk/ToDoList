package com.fr.fms.todolist.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fr.fms.todolist.models.User;

public interface IUserRepository extends JpaRepository<User, Long>{

}
