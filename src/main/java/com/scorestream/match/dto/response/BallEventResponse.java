package com.scorestream.match.dto.response;

import java.util.UUID;

public record BallEventResponse(

        Long id, UUID externalRefId,

        Long matchId, Long inningsId,

        Long strikerMatchPlayerId, Long strikerPlayerId, String strikerName,

        Long nonStrikerMatchPlayerId, Long nonStrikerPlayerId, String nonStrikerName,

        Long bowlerMatchPlayerId, Long bowlerPlayerId, String bowlerName,

        Integer overNumber, Integer ballNumber, Integer ballSequence,

        String ballType, String extraType,

        Integer batsmanRuns, Integer extraRuns, Integer totalRuns,

        boolean legalDelivery, boolean freeHit,

        boolean wicket, String wicketType,

        Long dismissedMatchPlayerId, Long dismissedPlayerId, String dismissedPlayerName,

        Long fielderMatchPlayerId, Long fielderPlayerId, String fielderName,

        String commentary) {
}