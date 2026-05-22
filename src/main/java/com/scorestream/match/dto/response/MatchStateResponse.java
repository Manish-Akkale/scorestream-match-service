package com.scorestream.match.dto.response;

import java.util.UUID;

public record MatchStateResponse(

        Long id, UUID externalRefId,

        Long matchId, Long currentInningsId,

        Long battingTeamId, String battingTeamName,

        Long bowlingTeamId, String bowlingTeamName,

        Long strikerMatchPlayerId, Long strikerPlayerId, String strikerName,

        Long nonStrikerMatchPlayerId, Long nonStrikerPlayerId, String nonStrikerName,

        Long bowlerMatchPlayerId, Long bowlerPlayerId, String bowlerName,

        Integer currentOver, Integer currentBall, Integer totalRuns, Integer totalWickets,

        String phase,

        boolean active) {
}