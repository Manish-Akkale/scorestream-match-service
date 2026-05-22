package com.scorestream.match.exception;

import org.springframework.http.HttpStatus;

public class BusinessException extends BaseException {

    public BusinessException(String message) {
        super(
                message,
                ErrorCode.BAD_REQUEST,
                HttpStatus.BAD_REQUEST
        );
    }
}