package com.example.controller;

import com.example.dto.response.TaskResponseDTO;
import com.example.dto.response.UserResponseDTO;
import com.example.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @GetMapping("users")
    public ResponseEntity<List<UserResponseDTO>> getAllUser() {
        List<UserResponseDTO> userResponseDTOList = adminService.getAllUser();
        return ResponseEntity.ok(userResponseDTOList);
    }

    @GetMapping("tasks")
    public ResponseEntity<List<TaskResponseDTO>> getAllTasks() {
        List<TaskResponseDTO> taskResponseDTOS = adminService.getAllTasks();
        return  ResponseEntity.ok(taskResponseDTOS);
    }

}
