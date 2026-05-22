package com.scorestream.match.dto.request;

import com.scorestream.match.constant.message.ValidationMessages;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record UpdateMatchRequest(

        Long seriesId,

        Long venueId,

        Long homeTeamId,

        Long awayTeamId,

        @Positive(message = ValidationMessages.MATCH_NUMBER_POSITIVE)
        Integer matchNumber,

        @Size(max = 150, message = ValidationMessages.MATCH_TITLE_MAX)
        String title,

        @FutureOrPresent(message = ValidationMessages.MATCH_START_TIME_FUTURE_OR_PRESENT)
        LocalDateTime startTime
) {
}