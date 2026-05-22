package com.scorestream.match.exception;

import lombok.Builder;

import java.time.LocalDateTime;
import java.util.Map;

@Builder
public record ApiErrorResponse(
        boolean success,
        String message,
        ErrorCode errorCode,
        int status,
        String path,
        LocalDateTime timestamp,
        Map<String, String> errors
) {
}