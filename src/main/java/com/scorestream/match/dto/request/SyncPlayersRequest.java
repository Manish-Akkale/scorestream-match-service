package com.scorestream.match.dto.request;

import com.scorestream.match.constant.message.ValidationMessages;
import jakarta.validation.constraints.NotNull;

public record SyncPlayersRequest(

        @NotNull(message = ValidationMessages.STRIKER_ID_REQUIRED) Long strikerId,

        @NotNull(message = ValidationMessages.NON_STRIKER_ID_REQUIRED) Long nonStrikerId,

        @NotNull(message = ValidationMessages.BOWLER_ID_REQUIRED) Long bowlerId) {
}