package com.scorestream.match.dto.request;

import com.scorestream.match.constant.message.ValidationMessages;
import jakarta.validation.constraints.NotNull;

public record AssignWicketKeeperRequest(

        @NotNull(message = ValidationMessages.TEAM_ID_REQUIRED)
        Long teamId,

        @NotNull(message = ValidationMessages.PLAYER_ID_REQUIRED)
        Long playerId
) {
}