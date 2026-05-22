package com.scorestream.match.dto.response;

import java.util.UUID;

public record PlayerFieldingScorecardResponse(

        Long id, UUID externalRefId,

        Long matchId, Long inningsId,

        Long teamId, String teamName,

        Long matchPlayerId, Long playerId, String fielderName,

        Integer catches, Integer runOuts, Integer stumpings, Integer directHits, Integer assistedRunOuts,
        Integer totalDismissals,

        boolean active) {
}