package com.doc.Task_service.Controller;


import com.doc.Task_service.Model.AssignTaskRequest;
import com.doc.Task_service.Model.CreateTaskRequest;
import com.doc.Task_service.Model.Task;
import com.doc.Task_service.Model.UpdateStatusRequest;
import com.doc.Task_service.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public Task create(@RequestBody CreateTaskRequest request,
                       Authentication auth) {
        return taskService.create(request, auth.getName());
    }

    @PutMapping("/{id}/assign")
    public Task assign(@PathVariable String id,
                       @RequestBody AssignTaskRequest request,
                       Authentication auth) {
        return taskService.assign(id, request.getAssignedTo(), auth.getName());
    }

    @PutMapping("/{id}/status")
    public Task updateStatus(@PathVariable String id,
                             @RequestBody UpdateStatusRequest request,
                             Authentication auth) {
        return taskService.updateStatus(id, request.getStatus(), auth.getName());
    }



}
