package com.example.exception;

import lombok.Getter;

@Getter
public class TaskException extends RuntimeException {

    private final Integer code;
    private final String message;

    public TaskException(TaskExceptionEnum taskExceptionEnum) {
        this.code = taskExceptionEnum.getCode();
        this.message = taskExceptionEnum.getMessage();
    }
}
