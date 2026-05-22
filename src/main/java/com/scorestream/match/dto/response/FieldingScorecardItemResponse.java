package com.scorestream.match.dto.response;

public record FieldingScorecardItemResponse(

        Long fielderId,
        String fielderName,

        Integer catches,
        Integer runOuts,
        Integer stumpings,

        Integer directHits,
        Integer assistedRunOuts
) {
}