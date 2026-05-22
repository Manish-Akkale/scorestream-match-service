package com.scorestream.match.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record MatchResponse(

        Long id, UUID externalRefId,

        Long seriesId, String seriesName,

        Long venueId, String venueName,

        Long homeTeamId, String homeTeamName,

        Long awayTeamId, String awayTeamName,

        Integer matchNumber, String title, LocalDateTime startTime, String status,

        Long tossWinnerTeamId, String tossWinnerTeamName, String tossDecision,

        Long winnerTeamId, String winnerTeamName, String resultText,

        boolean active) {
}