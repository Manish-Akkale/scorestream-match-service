package com.scorestream.match.dto.request;

import com.scorestream.match.constant.message.ValidationMessages;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreatePenaltyEventRequest(

        Long inningsId,

        Long ballEventId,

        @NotNull(message = ValidationMessages.TEAM_ID_REQUIRED)
        Long teamId,

        @NotBlank(message = ValidationMessages.PENALTY_TYPE_REQUIRED)
        @Size(max = 30, message = ValidationMessages.PENALTY_TYPE_MAX)
        String type,

        @NotNull(message = ValidationMessages.PENALTY_RUNS_REQUIRED)
        @Min(value = 0, message = ValidationMessages.PENALTY_RUNS_MIN)
        @Max(value = 10, message = ValidationMessages.PENALTY_RUNS_MAX)
        Integer runs,

        @Size(max = 1000, message = ValidationMessages.PENALTY_REASON_MAX)
        String reason
) {
}