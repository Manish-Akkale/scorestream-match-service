package com.scorestream.match.dto.request;

import com.scorestream.match.constant.message.ValidationMessages;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CompleteMatchRequest(

        Long winnerTeamId,

        Long loserTeamId,

        @NotBlank(message = ValidationMessages.RESULT_TYPE_REQUIRED) @Size(max = 30, message = ValidationMessages.RESULT_TYPE_MAX) String resultType,

        @Min(value = 0, message = ValidationMessages.WIN_MARGIN_RUNS_MIN) Integer winMarginRuns,

        @Min(value = 0, message = ValidationMessages.WIN_MARGIN_WICKETS_MIN) Integer winMarginWickets,

        @Size(max = 1000, message = ValidationMessages.RESULT_TEXT_MAX) String resultText,

        @Size(max = 500, message = ValidationMessages.SHORT_RESULT_TEXT_MAX) String shortResultText) {
}