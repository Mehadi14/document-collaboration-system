package com.doc.project_service.service;


import com.doc.project_service.Model.Project;
import com.doc.project_service.Repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ProjectService {



    private final ProjectRepository projectRepository;
    private final UserClient userClient;

    public ProjectService(ProjectRepository projectRepository, UserClient userClient) {
        this.projectRepository = projectRepository;
        this.userClient = userClient;
    }

    public Project createProject(Project project) {
        project.setCreatedAt(LocalDateTime.now());
        return projectRepository.save(project);
    }

    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    public Project assignUser(String projectId,
                              String userId,
                              String token) {

        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found"));

        // Validate user exists
        userClient.getUserById(userId, token);

        project.getMembers().add(userId);

        return projectRepository.save(project);
    }

    public void deleteProject(String id) {
        projectRepository.deleteById(id);
    }
}
