package com.scorestream.match.controller;

import com.scorestream.match.constant.api.ApiPaths;
import com.scorestream.match.constant.message.SuccessMessages;
import com.scorestream.match.dto.request.AssignMatchOfficialsRequest;
import com.scorestream.match.dto.response.ApiResponse;
import com.scorestream.match.service.MatchOfficialService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(ApiPaths.MATCH_OFFICIALS)
@RequiredArgsConstructor
public class MatchOfficialController {

    private final MatchOfficialService matchOfficialService;

    @PostMapping
    public ApiResponse<Void> assignOfficials(@PathVariable Long matchId, @Valid @RequestBody AssignMatchOfficialsRequest request) {
        matchOfficialService.assignOfficials(matchId, request);

        return ApiResponse.success(null, SuccessMessages.OFFICIALS_ASSIGNED);
    }
}