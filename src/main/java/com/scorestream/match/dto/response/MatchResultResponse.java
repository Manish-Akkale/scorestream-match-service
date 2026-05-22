package com.scorestream.match.dto.response;

import java.util.UUID;

public record MatchResultResponse(

        Long id, UUID externalRefId,

        Long matchId,

        Long winnerTeamId, String winnerTeamName,

        Long loserTeamId, String loserTeamName,

        String resultType,

        Integer winMarginRuns, Integer winMarginWickets,

        String resultText, String shortResultText,

        boolean active) {
}