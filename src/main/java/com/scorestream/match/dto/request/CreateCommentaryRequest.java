package com.scorestream.match.dto.request;

import com.scorestream.match.constant.message.ValidationMessages;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateCommentaryRequest(

        @NotBlank(message = ValidationMessages.COMMENTARY_TEXT_REQUIRED)
        @Size(max = 1000, message = ValidationMessages.COMMENTARY_TEXT_MAX)
        String text,

        @Size(max = 500, message = ValidationMessages.SHORT_COMMENTARY_TEXT_MAX)
        String shortText
) {
}