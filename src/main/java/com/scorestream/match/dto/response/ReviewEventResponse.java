package com.scorestream.match.dto.response;

import java.util.UUID;

public record ReviewEventResponse(

        Long id,
        UUID externalRefId,

        Long matchId,
        Long inningsId,
        Long ballEventId,

        Long teamId,
        String teamName,

        Long playerId,
        String playerName,

        String type,
        String decision,
        String reason,

        Integer overNumber,
        Integer ballNumber,
        Integer ballSequence,

        boolean successful,
        boolean active
) {
}