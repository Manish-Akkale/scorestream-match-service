package com.scorestream.match.controller;

import com.scorestream.match.constant.api.ApiPaths;
import com.scorestream.match.constant.message.SuccessMessages;
import com.scorestream.match.dto.request.CreateMatchAwardRequest;
import com.scorestream.match.dto.request.UpdateMatchAwardRequest;
import com.scorestream.match.dto.response.ApiResponse;
import com.scorestream.match.dto.response.MatchAwardResponse;
import com.scorestream.match.service.MatchAwardService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(ApiPaths.MATCH_AWARDS)
@RequiredArgsConstructor
public class MatchAwardController {

    private final MatchAwardService matchAwardService;

    @PostMapping
    public ApiResponse<MatchAwardResponse> createAward(
            @PathVariable Long matchId,
            @Valid @RequestBody CreateMatchAwardRequest request
    ) {
        return ApiResponse.success(
                matchAwardService.createAward(matchId, request),
                SuccessMessages.MATCH_AWARD_CREATED
        );
    }

    @GetMapping
    public ApiResponse<List<MatchAwardResponse>> getMatchAwards(
            @PathVariable Long matchId
    ) {
        return ApiResponse.success(
                matchAwardService.getMatchAwards(matchId)
        );
    }

    @GetMapping("/{awardId}")
    public ApiResponse<MatchAwardResponse> getAwardById(
            @PathVariable Long awardId
    ) {
        return ApiResponse.success(
                matchAwardService.getAwardById(awardId)
        );
    }

    @PutMapping("/{awardId}")
    public ApiResponse<MatchAwardResponse> updateAward(
            @PathVariable Long awardId,
            @Valid @RequestBody UpdateMatchAwardRequest request
    ) {
        return ApiResponse.success(
                matchAwardService.updateAward(awardId, request),
                SuccessMessages.MATCH_AWARD_UPDATED
        );
    }

    @PatchMapping("/{awardId}/activate")
    public ApiResponse<Void> activateAward(
            @PathVariable Long awardId
    ) {
        matchAwardService.activateAward(awardId);

        return ApiResponse.success(
                null,
                SuccessMessages.MATCH_AWARD_ACTIVATED
        );
    }

    @PatchMapping("/{awardId}/deactivate")
    public ApiResponse<Void> deactivateAward(
            @PathVariable Long awardId
    ) {
        matchAwardService.deactivateAward(awardId);

        return ApiResponse.success(
                null,
                SuccessMessages.MATCH_AWARD_DEACTIVATED
        );
    }
}