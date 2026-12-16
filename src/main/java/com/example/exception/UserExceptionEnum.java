package com.example.exception;

import lombok.Getter;

@Getter
public enum UserExceptionEnum {

    USERNAME_ALREADY_EXISTS(1001, "Username already exists"),
    EMAIL_ALREADY_EXISTS(1002, "Email already exists"),
    METHOD_ARGUMENT_NOT_VALID(1003, "Method argument not valid"),
    BAD_CREDENTIALS(1004, "Bad credentials"),
    USERNAME_NOT_FOUND(1005, "Username not found"),
    ACCESS_DENIED(1006, "Access denied");

    private final Integer code;
    private final String message;

    UserExceptionEnum(Integer code, String message) {
        this.code = code;
        this.message = message;
    }
}