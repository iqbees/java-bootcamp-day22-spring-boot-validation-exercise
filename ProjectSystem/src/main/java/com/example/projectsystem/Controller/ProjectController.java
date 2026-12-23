package com.example.projectsystem.Controller;

import com.example.projectsystem.Api.ApiResponse;
import com.example.projectsystem.Model.Project;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/project")
public class ProjectController {

    private final List<Project> projects = new ArrayList<>();

    @GetMapping("/get")
    public ResponseEntity<List<Project>> getProjects() {
        return ResponseEntity.status(200).body(projects);
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse> addProject(@RequestBody @Valid Project project, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();

            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        if (!project.getStatus().equalsIgnoreCase("Not Started")) {
            return ResponseEntity.status(400).body(new ApiResponse("The status should start with Not Started"));
        }

        projects.add(project);
        return ResponseEntity.status(200).body(new ApiResponse("Project added successfully"));
    }

    @PutMapping("/update/{index}")
    public ResponseEntity<ApiResponse> updateProject(@PathVariable int index, @RequestBody @Valid Project project, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();

            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        Project oldProject = projects.get(index);

        if (oldProject.getStatus().equalsIgnoreCase("Completed")) {
            return ResponseEntity.status(400).body(new ApiResponse("This project is already completed"));
        }

        if (oldProject.getStatus().equalsIgnoreCase("Not Started")
                && !project.getStatus().equalsIgnoreCase("In Progress")) {
            return ResponseEntity.status(400).body(new ApiResponse("The status is currently Not Started, so the next status should be In Progress (You entered: " + project.getStatus() + ")."));
        }

        if (oldProject.getStatus().equalsIgnoreCase("In Progress")
                && !project.getStatus().equalsIgnoreCase("Completed")) {
            return ResponseEntity.status(400).body(new ApiResponse("The status is currently In Progress, so the next status should be Completed (You entered: " + project.getStatus() + ")."));
        }

        projects.set(index, project);
        return ResponseEntity.status(200).body(new ApiResponse("Project updated successfully"));
    }

    @DeleteMapping("/delete/{index}")
    public ResponseEntity<ApiResponse> deleteProject(@PathVariable int index) {
        projects.remove(index);
        return ResponseEntity.status(200).body(new ApiResponse("Project deleted successfully"));
    }

    @PutMapping("/update-status/{index}/{status}")
    public ResponseEntity<ApiResponse> updateProjectStatus(@PathVariable int index, @PathVariable String status) {
        Project project = projects.get(index);

        if (status.equalsIgnoreCase("Completed")) {
            return ResponseEntity.status(400).body(new ApiResponse("This project is already completed"));
        }

        if (project.getStatus().equalsIgnoreCase("Not Started")
                && !status.equalsIgnoreCase("In Progress")) {
            return ResponseEntity.status(400).body(new ApiResponse("The status is currently Not Started, so the next status should be In Progress (You entered: " + status + ")."));
        }

        if (project.getStatus().equalsIgnoreCase("In Progress")
                && !status.equalsIgnoreCase("Completed")) {
            return ResponseEntity.status(400).body(new ApiResponse("The status is currently In Progress, so the next status should be Completed (You entered: " + status + ")."));
        }

        project.setStatus(status);
        return ResponseEntity.status(200).body(new ApiResponse("Project status updated successfully"));
    }

    @GetMapping("/get-by-title/{title}")
    public ResponseEntity<?> getProjectByTitle(@PathVariable String title) {
        for (Project project : projects) {
            if (project.getTitle().equalsIgnoreCase(title)) {
                return ResponseEntity.status(200).body(project);
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("Project not found with that title"));
    }

    @GetMapping("/get-by-company/{name}")
    public ResponseEntity<?> getProjectsByCompanyName(@PathVariable String name) {
        List<Project> projectsByCompany = new ArrayList<>();
        for (Project project : projects) {
            if (project.getCompanyName().equalsIgnoreCase(name)) {
                projectsByCompany.add(project);
            }
        }
        return ResponseEntity.status(200).body(projectsByCompany);
    }
}