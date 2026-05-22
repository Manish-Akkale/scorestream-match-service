package com.scorestream.match.dto.request;

import com.scorestream.match.constant.message.ValidationMessages;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public record RecordBallRequest(

        @Size(max = 30, message = ValidationMessages.BALL_TYPE_MAX) String ballType,

        @Size(max = 30, message = ValidationMessages.EXTRA_TYPE_MAX) String extraType,

        @Min(value = 0, message = ValidationMessages.BATSMAN_RUNS_MIN) @Max(value = 6, message = ValidationMessages.BATSMAN_RUNS_MAX) Integer batsmanRuns,

        @Min(value = 0, message = ValidationMessages.EXTRA_RUNS_MIN) Integer extraRuns,

        Boolean legalDelivery,

        Boolean wicket,

        @Size(max = 30, message = ValidationMessages.WICKET_TYPE_MAX) String wicketType,

        Long dismissedPlayerId,

        Long fielderId,

        Boolean freeHit,

        @Size(max = 1000, message = ValidationMessages.COMMENTARY_MAX) String commentary) {
}