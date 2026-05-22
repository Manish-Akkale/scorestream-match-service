package com.scorestream.match.dto.response;

import java.util.List;

public record ScorecardResponse(

        Long matchId,

        String matchTitle,

        String status,

        List<InningsScorecardResponse> innings
) {
}