package com.fr.fms.todolist;

import java.util.Date;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.fr.fms.todolist.models.Task;
import com.fr.fms.todolist.models.User;
import com.fr.fms.todolist.repositories.ITaskRepository;
import com.fr.fms.todolist.repositories.IUserRepository;

@SpringBootApplication
public class TodolistApplication implements CommandLineRunner{

	ITaskRepository taskRepository;
	IUserRepository userRepository;

	public TodolistApplication(ITaskRepository taskRepository, IUserRepository userRepository ){
		this.taskRepository = taskRepository;
		this.userRepository = userRepository;
	}


	public static void main(String[] args) {
		SpringApplication.run(TodolistApplication.class, args);
	}

	@Override
	public void run(String... args){

		User martin = userRepository.save(
			new User(
				null,
				"Martin",
				"Lichalat",
				"m.lichalat@gmail.com",
				null)
		);
		User pierre = userRepository.save(
			new User(null,
				"Pierre",
				"Morrisot",
				"p.morrisot@gmail.com",
				null)
		);
		User francois = userRepository.save(
			new User(
				null,
				"François",
				"Verdier",
				"f.verdier@gmail.com",
				null)
		);


		taskRepository.save(
			new Task(
				null,
				"Ma tâche 1",
				new Date(),
				"Description",
				martin)
		);
		taskRepository.save(
			new Task(null,
				"Ma tâche 2",
				new Date(),
				"Description",
				pierre)
		);
		taskRepository.save(
			new Task(null,
				"Ma tâche 3",
				new Date(),
				"Description",
				francois)
		);
		taskRepository.save(
			new Task(
				null,
				"Ma tâche 4",
				new Date(),
				"Description",
				martin)
		);
		taskRepository.save(
			new Task(
				null,
				"Ma tâche 5",
				new Date(),
				"Description",
				pierre)
		);
		taskRepository.save(
			new Task(
				null,
				"Ma tâche 6",
				new Date(),
				"Description",
				francois)
		);

	}
}
