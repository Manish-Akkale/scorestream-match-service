package com.scorestream.match.dto.response;

import java.util.UUID;

public record VenueResponse(

        Long id,
        UUID externalRefId,

        String name,
        String city,
        String country,
        String countryCode,
        String timezone,
        String address,

        boolean active
) {
}