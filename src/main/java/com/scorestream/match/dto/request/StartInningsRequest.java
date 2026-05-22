package com.scorestream.match.dto.request;

import com.scorestream.match.constant.message.ValidationMessages;
import jakarta.validation.constraints.NotNull;

public record StartInningsRequest(

        @NotNull(message = ValidationMessages.BATTING_TEAM_ID_REQUIRED) Long battingTeamId,

        @NotNull(message = ValidationMessages.BOWLING_TEAM_ID_REQUIRED) Long bowlingTeamId) {
}