package com.scorestream.match.client.response;

import java.time.LocalDate;
import java.util.UUID;

public record PlayerClientResponse(

        Long id, UUID externalRefId,

        Long teamId, String teamName,

        String name, String shortName, String displayName,

        String role,

        String battingStyle, String bowlingStyle,

        Integer jerseyNumber,

        String country, String countryCode,

        LocalDate dateOfBirth,

        String profileImageUrl,

        boolean captain, boolean viceCaptain, boolean wicketKeeper, boolean active) {
}