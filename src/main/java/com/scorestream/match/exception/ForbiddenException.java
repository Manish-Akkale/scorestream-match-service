package com.scorestream.match.exception;

import org.springframework.http.HttpStatus;

public class ForbiddenException extends BaseException {

    public ForbiddenException(String message) {
        super(
                message,
                ErrorCode.FORBIDDEN,
                HttpStatus.FORBIDDEN
        );
    }
}