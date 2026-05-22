package com.scorestream.match.dto.request;

import com.scorestream.match.constant.message.ValidationMessages;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateMatchStatusRequest(

        @NotBlank(message = ValidationMessages.MATCH_STATUS_REQUIRED)
        @Size(max = 30, message = ValidationMessages.MATCH_STATUS_MAX)
        String status
) {
}