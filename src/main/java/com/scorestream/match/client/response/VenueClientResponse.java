package com.scorestream.match.client.response;

import java.util.UUID;

public record VenueClientResponse(

        Long id, UUID externalRefId,

        String name, String city, String country, String countryCode, String timezone, String address,

        boolean active) {
}