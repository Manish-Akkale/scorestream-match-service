package com.scorestream.match.dto.response;

import java.util.UUID;

public record PowerplayResponse(

        Long id, UUID externalRefId,

        Long matchId, Long inningsId,

        String type,

        Integer startOver, Integer endOver,

        Integer runs, Integer wickets,

        boolean active) {
}