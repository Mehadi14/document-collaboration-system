package com.doc.Task_service.service;


import com.doc.Task_service.Config.TaskEventProducer;
import com.doc.Task_service.Model.CreateTaskRequest;
import com.doc.Task_service.Model.Task;
import com.doc.Task_service.Repo.TaskRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class TaskService {



    private final TaskRepository taskRepository;
    private final TaskEventProducer producer;

    public TaskService(TaskRepository taskRepository, TaskEventProducer producer) {
        this.taskRepository = taskRepository;
        this.producer = producer;
    }

    public Task create(CreateTaskRequest request, String email) {

        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setCreatedBy(email);
        task.setStatus("TODO");
        task.setCreatedAt(LocalDateTime.now());

        Task saved = taskRepository.save(task);

        producer.sendEvent("Task Created: " + saved.getId());

        return saved;
    }

    public Task assign(String id, String assignedTo, String email) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        if (!task.getCreatedBy().equals(email)) {
            throw new RuntimeException("Only creator can assign");
        }

        task.setAssignedTo(assignedTo);

        producer.sendEvent("Task Assigned to: " + assignedTo);

        return taskRepository.save(task);
    }

    public Task updateStatus(String id, String status, String email) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        if (!email.equals(task.getAssignedTo())) {
            throw new RuntimeException("Only assignee can update status");
        }

        task.setStatus(status);

        if (status.equals("DONE")) {
            producer.sendEvent("Task Completed: " + id);
        }

        return taskRepository.save(task);
    }
}
