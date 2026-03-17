package com.notification.service.Config;


import com.notification.service.Repository.NotificationRepository;
import com.notification.service.model.Notification;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class TaskEventConsumer {


    private final NotificationRepository repository;

    public TaskEventConsumer(NotificationRepository repository) {
        this.repository = repository;
    }

    @KafkaListener(topics = "task-events", groupId = "notification-group")
    public void consume(String message) {

        log.info("Received Event: {}", message);

        Notification notification = new Notification();
        notification.setMessage(message);
        notification.setCreatedAt(LocalDateTime.now());

        repository.save(notification);

}
