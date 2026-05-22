package com.scorestream.match.controller;

import com.scorestream.match.constant.api.ApiPaths;
import com.scorestream.match.constant.message.SuccessMessages;
import com.scorestream.match.dto.response.ApiResponse;
import com.scorestream.match.dto.response.MatchStateResponse;
import com.scorestream.match.service.MatchStateService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(ApiPaths.MATCH_STATE)
@RequiredArgsConstructor
public class MatchStateController {

    private final MatchStateService matchStateService;

    @PostMapping("/initialize")
    public ApiResponse<Void> initializeMatchState(@PathVariable Long matchId) {
        matchStateService.initializeMatchState(matchId);

        return ApiResponse.success(null, SuccessMessages.MATCH_STATE_INITIALIZED);
    }

    @GetMapping
    public ApiResponse<MatchStateResponse> getMatchState(@PathVariable Long matchId) {
        return ApiResponse.success(matchStateService.getMatchState(matchId));
    }
}