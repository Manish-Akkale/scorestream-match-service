package com.scorestream.match.dto.response;

import java.math.BigDecimal;
import java.util.List;

public record InningsScorecardResponse(

        Long inningsId,

        Integer inningsNumber,

        Long battingTeamId,
        String battingTeamName,

        Long bowlingTeamId,
        String bowlingTeamName,

        Integer totalRuns,
        Integer totalWickets,

        BigDecimal totalOvers,

        Integer totalBalls,

        Integer targetRuns,
        Integer requiredRuns,

        String status,

        List<BattingScorecardItemResponse> batting,

        List<BowlingScorecardItemResponse> bowling,

        List<FieldingScorecardItemResponse> fielding,

        List<FallOfWicketItemResponse> fallOfWickets,

        List<PartnershipItemResponse> partnerships
) {
}