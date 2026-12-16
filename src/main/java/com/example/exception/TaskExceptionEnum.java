package com.example.exception;

import lombok.Getter;

@Getter
public enum TaskExceptionEnum {

    TASK_NOT_FOUND(2000, "Task not found"),
    ACCESS_DENIED(2001, "Access denied"),
    METHOD_ARGUMENT_NOT_VALID(2002, "Method argument not valid");

    private final Integer code;
    private final String message;

    TaskExceptionEnum(Integer code, String message) {
        this.code = code;
        this.message = message;
    }
}
