package com.scorestream.match.dto.response;

import java.util.UUID;

public record OfficialResponse(

        Long id,
        UUID externalRefId,

        String name,

        String country,
        String countryCode,

        String profileImageUrl,

        boolean active
) {
}