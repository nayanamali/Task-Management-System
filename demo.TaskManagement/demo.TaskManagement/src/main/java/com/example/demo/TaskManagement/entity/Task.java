package com.example.demo.TaskManagement.entity;

import java.io.ObjectInputFilter.Status;
import java.time.LocalDate;

import jakarta.annotation.Generated;
import jakarta.annotation.Priority;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name="Task")
public class Task {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	Integer id;
	
	@NotBlank(message="Title must not be empty")
	String tile;
	
	@NotBlank
	String description;
	
	@NotBlank(message="Field must not be empty")
	String assignedTo;
	
	@Enumerated(EnumType.STRING)
	private Priority priority;
	
	@Enumerated(EnumType.STRING)
	private Status status;
	
	@Future(message="Date must not be in past")
	LocalDate enddate;

	public Task() {
		super();
	}

	public Task(Integer id, String tile, String description, String assignedTo, Priority priority, Status status,
			LocalDate enddate) {
		super();
		this.id = id;
		this.tile = tile;
		this.description = description;
		this.assignedTo = assignedTo;
		this.priority = priority;
		this.status = status;
		this.enddate = enddate;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getTile() {
		return tile;
	}

	public void setTile(String tile) {
		this.tile = tile;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getAssignedTo() {
		return assignedTo;
	}

	public void setAssignedTo(String assignedTo) {
		this.assignedTo = assignedTo;
	}

	public Priority getPriority() {
		return priority;
	}

	public void setPriority(Priority priority) {
		this.priority = priority;
	}

	public Status getStatus() {
		return status;
	}

	public void setStatus(Status status) {
		this.status = status;
	}

	public LocalDate getEnddate() {
		return enddate;
	}

	public void setEnddate(LocalDate enddate) {
		this.enddate = enddate;
	}
}
