package com.scorestream.match.client.response;

import java.util.UUID;

public record TeamClientResponse(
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