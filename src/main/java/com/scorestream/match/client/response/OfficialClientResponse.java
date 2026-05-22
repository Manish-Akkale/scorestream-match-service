package com.scorestream.match.client.response;

import java.util.UUID;

public record OfficialClientResponse(

        Long id, UUID externalRefId,

        String name,

        String country, String countryCode,

        String profileImageUrl,

        boolean active) {
}