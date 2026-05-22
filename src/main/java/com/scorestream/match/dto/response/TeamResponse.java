package com.scorestream.match.dto.response;

import java.util.UUID;

public record TeamResponse(

        Long id,
        UUID externalRefId,

        String name,
        String shortName,

        String country,
        String countryCode,

        String logoUrl,

        boolean active
) {
}