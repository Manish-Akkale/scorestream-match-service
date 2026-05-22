package com.scorestream.match.dto.response;

import java.util.UUID;

public record TossResultResponse(

        Long id, UUID externalRefId,

        Long matchId,

        Long tossWinnerTeamId, String tossWinnerTeamName,

        String decision, String description) {
}