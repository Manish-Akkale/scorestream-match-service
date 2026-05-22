package com.scorestream.match.dto.response;

import java.util.UUID;

public record MatchPlayerResponse(

        Long id,
        UUID externalRefId,

        Long matchId,

        Long teamId,
        String teamName,

        Long playerId,
        String playerName,

        String role,
        String status,

        Integer battingPosition,
        Integer bowlingPosition,

        boolean playingXi,
        boolean substitute,
        boolean captain,
        boolean viceCaptain,
        boolean wicketKeeper,
        boolean active
) {
}