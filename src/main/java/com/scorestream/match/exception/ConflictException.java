package com.scorestream.match.exception;

import org.springframework.http.HttpStatus;

public class ConflictException extends BaseException {

    public ConflictException(String message) {
        super(
                message,
                ErrorCode.CONFLICT,
                HttpStatus.CONFLICT
        );
    }
}