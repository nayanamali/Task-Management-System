package com.example.demo.TaskManagement.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.TaskManagement.entity.Status;
import com.example.demo.TaskManagement.entity.Task;

@Repository
public interface TaskRepository  extends JpaRepository<Task,Integer>{

	  long countByStatus(Status pending);
}
