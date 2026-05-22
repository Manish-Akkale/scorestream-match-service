package com.scorestream.match.dto.request;

import com.scorestream.match.constant.message.ValidationMessages;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateReviewEventRequest(

        Long inningsId,

        Long ballEventId,

        @NotNull(message = ValidationMessages.TEAM_ID_REQUIRED)
        Long teamId,

        Long playerId,

        @NotBlank(message = ValidationMessages.REVIEW_TYPE_REQUIRED)
        @Size(max = 30, message = ValidationMessages.REVIEW_TYPE_MAX)
        String type,

        @NotBlank(message = ValidationMessages.REVIEW_DECISION_REQUIRED)
        @Size(max = 30, message = ValidationMessages.REVIEW_DECISION_MAX)
        String decision,

        @Size(max = 1000, message = ValidationMessages.REVIEW_REASON_MAX)
        String reason
) {
}