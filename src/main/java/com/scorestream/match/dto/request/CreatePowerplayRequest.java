package com.scorestream.match.dto.request;

import com.scorestream.match.constant.message.ValidationMessages;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreatePowerplayRequest(

        @NotNull(message = ValidationMessages.INNINGS_ID_REQUIRED) Long inningsId,

        @NotBlank(message = ValidationMessages.POWERPLAY_TYPE_REQUIRED) @Size(max = 30, message = ValidationMessages.POWERPLAY_TYPE_MAX) String type,

        @NotNull(message = ValidationMessages.POWERPLAY_START_OVER_REQUIRED) @Min(value = 0, message = ValidationMessages.POWERPLAY_START_OVER_MIN) Integer startOver,

        @NotNull(message = ValidationMessages.POWERPLAY_END_OVER_REQUIRED) @Min(value = 0, message = ValidationMessages.POWERPLAY_END_OVER_MIN) Integer endOver) {
}