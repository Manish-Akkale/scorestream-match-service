package com.scorestream.match.dto.response;

import java.math.BigDecimal;
import java.util.UUID;

public record PlayerBowlingScorecardResponse(

        Long id,
        UUID externalRefId,

        Long matchId,
        Long inningsId,

        Long teamId,
        String teamName,

        Long matchPlayerId,
        Long playerId,
        String bowlerName,

        String status,

        BigDecimal overs,
        Integer balls,
        Integer maidens,
        Integer runsConceded,
        Integer wickets,
        Integer dotBalls,
        Integer wides,
        Integer noBalls,
        BigDecimal economy,

        boolean active
) {
}