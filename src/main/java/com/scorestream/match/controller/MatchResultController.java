package com.scorestream.match.controller;

import com.scorestream.match.constant.api.ApiPaths;
import com.scorestream.match.constant.message.SuccessMessages;
import com.scorestream.match.dto.request.CompleteMatchRequest;
import com.scorestream.match.dto.response.ApiResponse;
import com.scorestream.match.dto.response.MatchResultResponse;
import com.scorestream.match.service.MatchResultService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(ApiPaths.MATCH_RESULT)
@RequiredArgsConstructor
public class MatchResultController {

    private final MatchResultService matchResultService;

    @PostMapping("/complete")
    public ApiResponse<Void> completeMatch(@PathVariable Long matchId, @Valid @RequestBody CompleteMatchRequest request) {
        matchResultService.completeMatch(matchId, request);

        return ApiResponse.success(null, SuccessMessages.MATCH_COMPLETED);
    }

    @GetMapping
    public ApiResponse<MatchResultResponse> getMatchResult(@PathVariable Long matchId) {
        return ApiResponse.success(matchResultService.getMatchResult(matchId));
    }
}