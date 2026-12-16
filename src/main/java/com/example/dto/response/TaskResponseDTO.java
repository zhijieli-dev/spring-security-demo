package com.example.dto.response;

import com.example.entity.TaskStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TaskResponseDTO {
    private Long id;
    private String title;
    private String description;
    private TaskStatus status;

    private String username;

    public TaskResponseDTO() {}

    public TaskResponseDTO(Long id, String title, String description, TaskStatus status, String username) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.username = username;
    }
}
