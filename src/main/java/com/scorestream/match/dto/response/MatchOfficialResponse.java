package com.scorestream.match.dto.response;

import java.util.UUID;

public record MatchOfficialResponse(

        Long id, UUID externalRefId,

        Long matchId,

        Long officialId, String officialName,

        String role, Integer displayOrder,

        boolean active) {
}