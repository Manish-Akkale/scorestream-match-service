package com.scorestream.match.dto.request;

import com.scorestream.match.constant.message.ValidationMessages;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record MatchOfficialAssignmentDto(

        @NotNull(message = ValidationMessages.OFFICIAL_ID_REQUIRED) Long officialId,

        @NotBlank(message = ValidationMessages.OFFICIAL_ROLE_REQUIRED) @Size(max = 30, message = ValidationMessages.OFFICIAL_ROLE_MAX) String role,

        @Min(value = 0, message = ValidationMessages.DISPLAY_ORDER_MIN) Integer displayOrder) {
}