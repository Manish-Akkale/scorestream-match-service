package com.scorestream.match.dto.response;

import java.math.BigDecimal;
import java.util.UUID;

public record PlayerBattingScorecardResponse(

        Long id,
        UUID externalRefId,

        Long matchId,
        Long inningsId,

        Long teamId,
        String teamName,

        Long matchPlayerId,
        Long playerId,
        String batterName,

        Long bowlerMatchPlayerId,
        Long bowlerPlayerId,
        String bowlerName,

        Long fielderMatchPlayerId,
        Long fielderPlayerId,
        String fielderName,

        String dismissalType,
        String status,

        Integer runs,
        Integer balls,
        Integer fours,
        Integer sixes,
        Integer dotBalls,
        BigDecimal strikeRate,

        boolean active
) {
}