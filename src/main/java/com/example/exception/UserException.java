package com.example.exception;

import lombok.Getter;

@Getter
public class UserException extends RuntimeException {

    private final Integer code;
    private final String message;

    public UserException(UserExceptionEnum userExceptionEnum) {
        this.code = userExceptionEnum.getCode();
        this.message = userExceptionEnum.getMessage();
    }
}
