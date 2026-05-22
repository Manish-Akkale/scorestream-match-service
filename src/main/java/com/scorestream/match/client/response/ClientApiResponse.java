package com.scorestream.match.client.response;

public record ClientApiResponse<T>(
        boolean success,
        String message,
        T data
) {
}