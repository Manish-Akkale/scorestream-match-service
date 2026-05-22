package com.scorestream.match.dto.request;

import com.scorestream.match.constant.message.ValidationMessages;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record AnnouncePlayingXiRequest(

        @NotNull(message = ValidationMessages.TEAM_ID_REQUIRED) Long teamId,

        @NotEmpty(message = ValidationMessages.PLAYING_XI_REQUIRED) @Size(min = 11, max = 11, message = ValidationMessages.PLAYING_XI_SIZE) List<@NotNull(message = ValidationMessages.PLAYER_ID_REQUIRED) Long> playerIds) {
}