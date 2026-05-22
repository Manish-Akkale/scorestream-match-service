package com.scorestream.match.dto.response;

import java.util.UUID;

public record CommentaryEventResponse(

        Long id,
        UUID externalRefId,

        Long matchId,
        Long inningsId,
        Long ballEventId,

        Integer overNumber,
        Integer ballNumber,
        Integer ballSequence,

        String text,
        String shortText,

        boolean pinned,
        boolean active
) {
}