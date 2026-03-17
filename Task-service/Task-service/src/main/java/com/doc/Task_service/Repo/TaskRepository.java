package com.doc.Task_service.Repo;

import com.doc.Task_service.Model.Task;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface TaskRepository extends MongoRepository<Task, String> {

    List<Task> findByAssignedTo(String email);

    List<Task> findByCreatedBy(String email);
}
