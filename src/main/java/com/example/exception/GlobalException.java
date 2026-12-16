package com.example.exception;

import com.example.dto.response.MessageResponseDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalException extends RuntimeException {

    @ExceptionHandler(UserException.class)
    public ResponseEntity<MessageResponseDTO> userException(UserException exception) {
        log.error("UserException: {} - {}", exception.getCode(), exception.getMessage());
        MessageResponseDTO messageResponseDTO = new MessageResponseDTO(exception.getCode(), exception.getMessage());
        return ResponseEntity.badRequest().body(messageResponseDTO);
    }

    @ExceptionHandler(TaskException.class)
    public ResponseEntity<MessageResponseDTO> taskException(TaskException exception) {
        log.error("TaskException: {} - {}", exception.getCode(), exception.getMessage());
        MessageResponseDTO messageResponseDTO = new MessageResponseDTO(exception.getCode(), exception.getMessage());
        return ResponseEntity.badRequest().body(messageResponseDTO);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<MessageResponseDTO> methodArgumentNotValidException(MethodArgumentNotValidException exception) {
        log.error("MethodArgumentNotValidException: {}", exception.getMessage());
        MessageResponseDTO messageResponseDTO = new MessageResponseDTO(400, "Invalid input");
        return ResponseEntity.badRequest().body(messageResponseDTO);
    }

}
