package com.scorestream.match.dto.response;

import java.time.LocalDate;
import java.util.UUID;

public record PlayerResponse(

        Long id,
        UUID externalRefId,

        Long teamId,
        String teamName,

        String name,
        String shortName,
        String displayName,

        String role,

        String battingStyle,
        String bowlingStyle,

        Integer jerseyNumber,

        String country,
        String countryCode,

        LocalDate dateOfBirth,

        String profileImageUrl,

        boolean captain,
        boolean viceCaptain,
        boolean wicketKeeper,
        boolean active
) {
}