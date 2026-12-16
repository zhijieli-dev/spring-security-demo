package com.example.controller;

import com.example.dto.request.TaskRequestDTO;
import com.example.dto.response.MessageResponseDTO;
import com.example.dto.response.TaskResponseDTO;
import com.example.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @GetMapping
    public ResponseEntity<List<TaskResponseDTO>> getAllTask(Authentication authentication) {
        List<TaskResponseDTO> list = taskService.getAllTask(authentication.getName());
        return ResponseEntity.ok().body(list);
    }

    @GetMapping("{id}")
    public ResponseEntity<TaskResponseDTO> getTaskById(@PathVariable Long id, Authentication authentication) {
        TaskResponseDTO taskResponseDTO = taskService.getTaskById(id, authentication.getName());
        return ResponseEntity.ok().body(taskResponseDTO);
    }

    @PostMapping
    public ResponseEntity<TaskResponseDTO> createTask(@RequestBody @Valid TaskRequestDTO taskRequestDTO, Authentication authentication) {
        TaskResponseDTO taskResponseDTO = taskService.createTask(taskRequestDTO, authentication);
        return ResponseEntity.ok().body(taskResponseDTO);
    }

    @PutMapping ("{id}")
    public ResponseEntity<TaskResponseDTO> updateTask(@PathVariable("id") Long id, @RequestBody @Valid TaskRequestDTO taskRequestDTO, Authentication authentication) {
        TaskResponseDTO taskResponseDTO = taskService.updateTask(id, taskRequestDTO, authentication.getName());
        return ResponseEntity.ok().body(taskResponseDTO);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<MessageResponseDTO> deleteTask(@PathVariable("id") Long id, Authentication authentication) {
        taskService.deleteTask(id, authentication.getName());
        MessageResponseDTO messageResponseDTO = new MessageResponseDTO(200, "Delete task successfully");
        return ResponseEntity.ok().body(messageResponseDTO);
    }
}
