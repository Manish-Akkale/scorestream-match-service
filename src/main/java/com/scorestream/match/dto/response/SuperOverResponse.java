package com.scorestream.match.dto.response;

import java.util.UUID;

public record SuperOverResponse(

        Long id, UUID externalRefId,

        Long matchId, Long inningsId,

        Long battingTeamId, String battingTeamName,

        Long bowlingTeamId, String bowlingTeamName,

        Long winnerTeamId, String winnerTeamName,

        Integer superOverNumber,

        Integer runs, Integer wickets, Integer balls,

        String resultText,

        boolean completed, boolean active) {
}