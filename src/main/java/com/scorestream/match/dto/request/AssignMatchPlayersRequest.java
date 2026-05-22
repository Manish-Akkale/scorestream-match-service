package com.scorestream.match.dto.request;

import com.scorestream.match.constant.message.ValidationMessages;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

import java.util.List;

public record AssignMatchPlayersRequest(

        @NotEmpty(message = ValidationMessages.MATCH_PLAYERS_REQUIRED) @Size(max = 30, message = ValidationMessages.MATCH_PLAYERS_MAX) List<@Valid MatchPlayerAssignmentDto> players) {
}