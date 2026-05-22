package com.scorestream.match.dto.request;

import com.scorestream.match.constant.message.ValidationMessages;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record DeclareSuperOverWinnerRequest(

        @NotNull(message = ValidationMessages.WINNER_TEAM_ID_REQUIRED)
        Long winnerTeamId,

        @Size(max = 1000, message = ValidationMessages.RESULT_TEXT_MAX)
        String resultText
) {
}