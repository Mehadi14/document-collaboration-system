package com.doc.project_service.controller;


import com.doc.project_service.Model.Project;
import com.doc.project_service.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/projects")
@RequiredArgsConstructor
public class ProjectController {



    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @PostMapping
    public Project create(@RequestBody Project project) {
        return projectService.createProject(project);
    }

    @GetMapping
    public List<Project> getAll() {
        return projectService.getAllProjects();
    }

    @PostMapping("/{projectId}/assign/{userId}")
    public Project assignUser(@PathVariable String projectId,
                              @PathVariable String userId,
                              @RequestHeader("Authorization") String token) {

        return projectService.assignUser(projectId, userId, token);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable String id) {
        projectService.deleteProject(id);
        return "Deleted Successfully";
    }
}
