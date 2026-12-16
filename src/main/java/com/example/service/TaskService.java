package com.example.service;

import com.example.dto.request.TaskRequestDTO;
import com.example.dto.response.TaskResponseDTO;
import com.example.entity.Task;
import com.example.entity.User;
import com.example.exception.TaskException;
import com.example.exception.TaskExceptionEnum;
import com.example.exception.UserException;
import com.example.exception.UserExceptionEnum;
import com.example.repositories.TaskRepository;
import com.example.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public List<TaskResponseDTO> getAllTask(String name) {
        List<Task> taskList = taskRepository.findByUser_Username(name);

        List<TaskResponseDTO> result = new ArrayList<>();
        taskList.forEach(task -> {
            TaskResponseDTO taskResponseDTO = new TaskResponseDTO();
            taskResponseDTO.setId(task.getId());
            taskResponseDTO.setDescription(task.getDescription());
            taskResponseDTO.setTitle(task.getTitle());
            taskResponseDTO.setStatus(task.getStatus());
            taskResponseDTO.setUsername(task.getUser().getUsername());
            result.add(taskResponseDTO);
        });

        return result;
    }

    public TaskResponseDTO getTaskById(Long id, String name) {
        Task task =  taskRepository.findByIdAndUser_Username(id, name).orElseThrow(() -> new TaskException(TaskExceptionEnum.TASK_NOT_FOUND));

        TaskResponseDTO taskResponseDTO = new TaskResponseDTO();
        taskResponseDTO.setId(task.getId());
        taskResponseDTO.setDescription(task.getDescription());
        taskResponseDTO.setTitle(task.getTitle());
        taskResponseDTO.setStatus(task.getStatus());
        taskResponseDTO.setUsername(task.getUser().getUsername());

        return taskResponseDTO;
    }

    @Transactional
    public TaskResponseDTO createTask(TaskRequestDTO taskRequestDTO, Authentication authentication) {
        User user = userRepository.findByUsername(authentication.getName()).orElseThrow(() -> new UserException(UserExceptionEnum.USERNAME_NOT_FOUND));

        Task task = new Task();
        task.setUser(user);
        task.setDescription(taskRequestDTO.description());
        task.setTitle(taskRequestDTO.title());
        task.setStatus(taskRequestDTO.status());
        task = taskRepository.save(task);

        TaskResponseDTO taskResponseDTO = new TaskResponseDTO();
        taskResponseDTO.setId(task.getId());
        taskResponseDTO.setDescription(task.getDescription());
        taskResponseDTO.setTitle(task.getTitle());
        taskResponseDTO.setStatus(task.getStatus());
        taskResponseDTO.setUsername(task.getUser().getUsername());

        return taskResponseDTO;
    }

    @Transactional
    public TaskResponseDTO updateTask(Long id, TaskRequestDTO taskRequestDTO, String name) {
        Task task = taskRepository.findByIdAndUser_Username(id, name).orElseThrow(() -> new TaskException(TaskExceptionEnum.TASK_NOT_FOUND));

        if(taskRequestDTO.title() != null) {
            task.setTitle(taskRequestDTO.title());
        }
        if(taskRequestDTO.description() != null) {
            task.setDescription(taskRequestDTO.description());
        }
        if(taskRequestDTO.status() != null) {
            task.setStatus(taskRequestDTO.status());
        }
        
        task = taskRepository.save(task);
        
        TaskResponseDTO taskResponseDTO = new TaskResponseDTO();
        taskResponseDTO.setId(task.getId());
        taskResponseDTO.setDescription(task.getDescription());
        taskResponseDTO.setTitle(task.getTitle());
        taskResponseDTO.setStatus(task.getStatus());
        taskResponseDTO.setUsername(task.getUser().getUsername());

        return taskResponseDTO;
    }

    @Transactional
    public void deleteTask(Long id, String name) {
        Task task = taskRepository.findByIdAndUser_Username(id, name).orElseThrow(() -> new TaskException(TaskExceptionEnum.TASK_NOT_FOUND));
        taskRepository.delete(task);
    }
}
