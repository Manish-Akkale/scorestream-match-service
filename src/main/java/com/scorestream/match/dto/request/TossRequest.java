package com.scorestream.match.dto.request;

import com.scorestream.match.constant.message.ValidationMessages;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record TossRequest(

        @NotNull(message = ValidationMessages.TOSS_WINNER_TEAM_ID_REQUIRED)
        Long tossWinnerTeamId,

        @NotBlank(message = ValidationMessages.TOSS_DECISION_REQUIRED)
        @Size(max = 30, message = ValidationMessages.TOSS_DECISION_MAX)
        String decision
) {
}