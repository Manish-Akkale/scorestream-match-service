package com.scorestream.match.dto.request;

import com.scorestream.match.constant.message.ValidationMessages;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record MatchPlayerAssignmentDto(

        @NotNull(message = ValidationMessages.TEAM_ID_REQUIRED) Long teamId,

        @NotNull(message = ValidationMessages.PLAYER_ID_REQUIRED) Long playerId,

        @Size(max = 30, message = ValidationMessages.MATCH_PLAYER_ROLE_MAX) String role,

        @Size(max = 30, message = ValidationMessages.MATCH_PLAYER_STATUS_MAX) String status,

        @Min(value = 1, message = ValidationMessages.BATTING_POSITION_MIN) Integer battingPosition,

        @Min(value = 1, message = ValidationMessages.BOWLING_POSITION_MIN) Integer bowlingPosition) {
}