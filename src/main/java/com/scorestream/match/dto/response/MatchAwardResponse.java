package com.scorestream.match.dto.response;

import java.util.UUID;

public record MatchAwardResponse(

        Long id,
        UUID externalRefId,

        Long matchId,

        Long teamId,
        String teamName,

        Long matchPlayerId,
        Long playerId,
        String playerName,

        String awardType,
        String title,
        String description,

        boolean active
) {
}