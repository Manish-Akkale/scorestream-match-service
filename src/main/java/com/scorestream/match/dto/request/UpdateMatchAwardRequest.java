package com.scorestream.match.dto.request;

import com.scorestream.match.constant.message.ValidationMessages;
import jakarta.validation.constraints.Size;

public record UpdateMatchAwardRequest(

        Long matchPlayerId,

        @Size(max = 30, message = ValidationMessages.MATCH_AWARD_TYPE_MAX) String awardType,

        @Size(max = 150, message = ValidationMessages.MATCH_AWARD_TITLE_MAX) String title,

        @Size(max = 1000, message = ValidationMessages.MATCH_AWARD_DESCRIPTION_MAX) String description) {
}