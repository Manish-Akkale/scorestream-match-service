package com.scorestream.match.dto.response;

import java.math.BigDecimal;

public record BattingScorecardItemResponse(

        Long batsmanId,
        String batsmanName,

        Integer battingPosition,

        String status,

        Integer runs,
        Integer ballsFaced,

        Integer fours,
        Integer sixes,

        Integer dotBalls,

        BigDecimal strikeRate,

        boolean out,

        String dismissalType,
        String dismissalText
) {
}