package com.scorestream.match.dto.response;

import java.util.UUID;

public record PartnershipResponse(

        Long id,
        UUID externalRefId,

        Long matchId,
        Long inningsId,

        Long teamId,
        String teamName,

        Long batsmanOneMatchPlayerId,
        Long batsmanOnePlayerId,
        String batsmanOneName,

        Long batsmanTwoMatchPlayerId,
        Long batsmanTwoPlayerId,
        String batsmanTwoName,

        Integer wicketNumber,

        Integer runs,
        Integer balls,

        Integer batsmanOneRuns,
        Integer batsmanOneBalls,

        Integer batsmanTwoRuns,
        Integer batsmanTwoBalls,

        Integer startBallSequence,
        Integer endBallSequence,

        boolean unbroken,
        boolean active
) {
}