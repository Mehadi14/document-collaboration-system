package com.doc.Task_service.Model;

import org.springframework.data.annotation.Id;

import java.time.LocalDateTime;

public class Task {

    @Id
    private String id;

    private String title;

    private String description;

    private String createdBy;

    private String assignedTo;

    private String status; // TODO, IN_PROGRESS, DONE

    private LocalDateTime createdAt;
}
