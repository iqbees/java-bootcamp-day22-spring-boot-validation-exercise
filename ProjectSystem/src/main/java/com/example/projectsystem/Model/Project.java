package com.example.projectsystem.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Project {

    @NotEmpty(message = "ID should be not empty")
    @Size(min = 3, message = "ID should be at least 3 characters long")
    private String id;

    @NotEmpty(message = "Title should be not empty")
    @Size(min = 9, message = "Title should be at least 9 characters long")
    private String title;

    @NotEmpty(message = "Description should be not empty")
    @Size(min = 16, message = "Description should be at least 16 characters long")
    private String description;

    @NotEmpty(message = "Status should be not empty")
    @Pattern(regexp = "^(?i)(not started|in progress|completed)$", message = "Status should be either 'not started', 'in progress', or 'completed'")
    private String status;

    @NotEmpty(message = "Company name should be not empty")
    @Size(min = 7, message = "Company name should be at least 7 characters long")
    private String companyName;
}