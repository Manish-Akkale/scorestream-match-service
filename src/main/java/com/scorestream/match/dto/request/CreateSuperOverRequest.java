package com.scorestream.match.dto.request;

import com.scorestream.match.constant.message.ValidationMessages;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record CreateSuperOverRequest(

        @NotNull(message = ValidationMessages.INNINGS_ID_REQUIRED)
        Long inningsId,

        @Min(value = 1, message = ValidationMessages.SUPER_OVER_NUMBER_MIN)
        Integer superOverNumber
) {
}