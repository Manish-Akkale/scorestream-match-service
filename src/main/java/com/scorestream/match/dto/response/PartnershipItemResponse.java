package com.scorestream.match.dto.response;

public record PartnershipItemResponse(

        Integer wicketNumber,

        String batsmanOneName,
        String batsmanTwoName,

        Integer runs,
        Integer balls,

        Integer batsmanOneRuns,
        Integer batsmanOneBalls,

        Integer batsmanTwoRuns,
        Integer batsmanTwoBalls,

        boolean unbroken
) {
}