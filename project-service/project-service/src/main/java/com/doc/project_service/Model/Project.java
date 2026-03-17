package com.doc.project_service.Model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Document("projects")
@Data
public class Project {


        @Id
        private String id;

        private String name;

        private String description;

        private List<String> members; // userIds

        private String createdBy;

        private LocalDateTime createdAt;

}
