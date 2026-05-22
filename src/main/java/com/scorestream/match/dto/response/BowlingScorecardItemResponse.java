package com.scorestream.match.dto.response;

import java.math.BigDecimal;

public record BowlingScorecardItemResponse(

        Long bowlerId,
        String bowlerName,

        String status,

        BigDecimal overs,

        Integer balls,

        Integer maidens,

        Integer runsConceded,

        Integer wickets,

        Integer dotBalls,

        Integer wides,
        Integer noBalls,

        BigDecimal economy
) {
}