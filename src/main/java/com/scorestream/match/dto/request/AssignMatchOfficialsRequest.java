package com.scorestream.match.dto.request;

import com.scorestream.match.constant.message.ValidationMessages;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

import java.util.List;

public record AssignMatchOfficialsRequest(

        @NotEmpty(message = ValidationMessages.OFFICIALS_REQUIRED) @Size(max = 10, message = ValidationMessages.OFFICIALS_MAX) List<@Valid MatchOfficialAssignmentDto> officials) {
}

