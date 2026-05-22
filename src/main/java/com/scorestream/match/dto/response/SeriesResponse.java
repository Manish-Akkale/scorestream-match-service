package com.scorestream.match.dto.response;

import java.time.LocalDate;
import java.util.UUID;

public record SeriesResponse(

        Long id,
        UUID externalRefId,

        String name,
        String shortName,
        String format,
        String season,
        String country,
        String status,

        LocalDate startDate,
        LocalDate endDate,

        String description,

        boolean featured,
        boolean active
) {
}