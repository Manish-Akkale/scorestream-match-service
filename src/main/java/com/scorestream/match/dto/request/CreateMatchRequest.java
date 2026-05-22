package com.scorestream.match.dto.request;

import com.scorestream.match.constant.message.ValidationMessages;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record CreateMatchRequest(

        @NotNull(message = ValidationMessages.SERIES_ID_REQUIRED)
        Long seriesId,

        @NotNull(message = ValidationMessages.VENUE_ID_REQUIRED)
        Long venueId,

        @NotNull(message = ValidationMessages.HOME_TEAM_ID_REQUIRED)
        Long homeTeamId,

        @NotNull(message = ValidationMessages.AWAY_TEAM_ID_REQUIRED)
        Long awayTeamId,

        @Positive(message = ValidationMessages.MATCH_NUMBER_POSITIVE)
        Integer matchNumber,

        @NotBlank(message = ValidationMessages.MATCH_TITLE_REQUIRED)
        @Size(max = 150, message = ValidationMessages.MATCH_TITLE_MAX)
        String title,

        @NotNull(message = ValidationMessages.MATCH_START_TIME_REQUIRED)
        @FutureOrPresent(message = ValidationMessages.MATCH_START_TIME_FUTURE_OR_PRESENT)
        LocalDateTime startTime
) {
}