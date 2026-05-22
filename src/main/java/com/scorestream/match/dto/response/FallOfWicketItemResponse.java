package com.scorestream.match.dto.response;

public record FallOfWicketItemResponse(

        Integer wicketNumber,

        Integer teamScore,

        String overText,

        String dismissedPlayerName,

        String description
) {
}