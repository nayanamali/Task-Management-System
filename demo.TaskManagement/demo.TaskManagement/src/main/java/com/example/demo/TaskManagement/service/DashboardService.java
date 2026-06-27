package com.example.demo.TaskManagement.service;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.TaskManagement.dto.DashboardResponse;
import com.example.demo.TaskManagement.entity.Status;
import com.example.demo.TaskManagement.repository.TaskRepository;

@Service
public class DashboardService {

    @Autowired
    private TaskRepository taskRepository;

    public DashboardResponse getDashboard() {

        long total = taskRepository.count();

        long pending =
                taskRepository.countByStatus(Status.PENDING);

        long progress =
                taskRepository.countByStatus(Status.IN_PROGRESS);

        long completed =
                taskRepository.countByStatus(Status.COMPLETED);

        return new DashboardResponse(
                total,
                pending,
                progress,
                completed
        );
    }

}