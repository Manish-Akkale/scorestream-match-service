package com.scorestream.match.dto.response;

import java.util.UUID;

public record PenaltyEventResponse(

        Long id, UUID externalRefId,

        Long matchId, Long inningsId, Long ballEventId,

        Long teamId, String teamName,

        String type,

        Integer runs, String reason,

        Integer overNumber, Integer ballNumber, Integer ballSequence,

        boolean active) {
}