package com.scorestream.match.dto.request;

import com.scorestream.match.constant.message.ValidationMessages;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateMatchAwardRequest(

        Long matchPlayerId,

        @NotBlank(message = ValidationMessages.MATCH_AWARD_TYPE_REQUIRED)
        @Size(max = 30, message = ValidationMessages.MATCH_AWARD_TYPE_MAX)
        String awardType,

        @NotBlank(message = ValidationMessages.MATCH_AWARD_TITLE_REQUIRED)
        @Size(max = 150, message = ValidationMessages.MATCH_AWARD_TITLE_MAX)
        String title,

        @Size(max = 1000, message = ValidationMessages.MATCH_AWARD_DESCRIPTION_MAX)
        String description
) {
}