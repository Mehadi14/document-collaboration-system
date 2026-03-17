package com.notification.service.model;


import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document("notifications")
@Data
public class Notification {

    @Id
    private String id;

    private String message;

    private LocalDateTime createdAt;
}
