package com.scorestream.match.controller;

import com.scorestream.match.constant.api.ApiPaths;
import com.scorestream.match.constant.message.SuccessMessages;
import com.scorestream.match.dto.request.CreateSuperOverRequest;
import com.scorestream.match.dto.request.DeclareSuperOverWinnerRequest;
import com.scorestream.match.dto.response.ApiResponse;
import com.scorestream.match.dto.response.SuperOverResponse;
import com.scorestream.match.service.SuperOverService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(ApiPaths.MATCH_SUPER_OVERS)
@RequiredArgsConstructor
public class SuperOverController {

    private final SuperOverService superOverService;

    @PostMapping
    public ApiResponse<SuperOverResponse> createSuperOver(
            @PathVariable Long matchId,
            @Valid @RequestBody CreateSuperOverRequest request
    ) {
        return ApiResponse.success(
                superOverService.createSuperOver(matchId, request),
                SuccessMessages.SUPER_OVER_CREATED
        );
    }

    @GetMapping
    public ApiResponse<List<SuperOverResponse>> getMatchSuperOvers(
            @PathVariable Long matchId
    ) {
        return ApiResponse.success(
                superOverService.getMatchSuperOvers(matchId)
        );
    }

    @GetMapping("/{superOverNumber}")
    public ApiResponse<SuperOverResponse> getSuperOverByNumber(
            @PathVariable Long matchId,
            @PathVariable Integer superOverNumber
    ) {
        return ApiResponse.success(
                superOverService.getSuperOverByNumber(
                        matchId,
                        superOverNumber
                )
        );
    }

    @PatchMapping("/{superOverNumber}/winner")
    public ApiResponse<Void> declareWinner(
            @PathVariable Long matchId,
            @PathVariable Integer superOverNumber,
            @Valid @RequestBody DeclareSuperOverWinnerRequest request
    ) {
        superOverService.declareWinner(
                matchId,
                superOverNumber,
                request
        );

        return ApiResponse.success(
                null,
                SuccessMessages.SUPER_OVER_WINNER_DECLARED
        );
    }

    @PatchMapping("/{superOverId}/deactivate")
    public ApiResponse<Void> deactivateSuperOver(
            @PathVariable Long superOverId
    ) {
        superOverService.deactivateSuperOver(superOverId);

        return ApiResponse.success(
                null,
                SuccessMessages.SUPER_OVER_DEACTIVATED
        );
    }
}