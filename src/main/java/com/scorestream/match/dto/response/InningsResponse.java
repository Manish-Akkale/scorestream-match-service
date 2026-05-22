package com.scorestream.match.dto.response;

import java.util.UUID;

public record InningsResponse(

        Long id, UUID externalRefId,

        Long matchId,

        Long battingTeamId, String battingTeamName,

        Long bowlingTeamId, String bowlingTeamName,

        Integer inningsNumber, String status,

        Integer runs, Integer wickets, Integer overs, Integer balls,

        boolean active) {
}