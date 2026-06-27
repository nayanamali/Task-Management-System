package com.example.demo.TaskManagement.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.TaskManagement.entity.Status;
import com.example.demo.TaskManagement.entity.Task;

public interface TaskRepository  extends JpaRepository<Task,Integer>{

	  long countByStatus(Status pending);
}
