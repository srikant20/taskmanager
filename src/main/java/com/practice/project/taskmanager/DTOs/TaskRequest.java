package com.practice.project.taskmanager.DTOs;

import com.practice.project.taskmanager.entities.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class TaskRequest {

    @NotBlank @Size(max = 200, message = "title length exceed it must be up to 200 characters.")
    private String title;

    private String description;
    private TaskStatus taskStatus;
}
