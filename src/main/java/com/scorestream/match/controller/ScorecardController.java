package com.scorestream.match.controller;

import com.scorestream.match.constant.api.ApiPaths;
import com.scorestream.match.dto.response.ApiResponse;
import com.scorestream.match.dto.response.PlayerBattingScorecardResponse;
import com.scorestream.match.dto.response.PlayerBowlingScorecardResponse;
import com.scorestream.match.dto.response.PlayerFieldingScorecardResponse;
import com.scorestream.match.service.ScorecardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(ApiPaths.MATCH_SCORECARD)
@RequiredArgsConstructor
public class ScorecardController {

    private final ScorecardService scorecardService;

    /*
     * =========================================
     * MATCH SCORECARD
     * =========================================
     */

    @GetMapping("/batting")
    public ApiResponse<List<PlayerBattingScorecardResponse>> getBattingScorecardByMatch(
            @PathVariable Long matchId
    ) {
        return ApiResponse.success(
                scorecardService.getBattingScorecardByMatch(matchId)
        );
    }

    @GetMapping("/bowling")
    public ApiResponse<List<PlayerBowlingScorecardResponse>> getBowlingScorecardByMatch(
            @PathVariable Long matchId
    ) {
        return ApiResponse.success(
                scorecardService.getBowlingScorecardByMatch(matchId)
        );
    }

    @GetMapping("/fielding")
    public ApiResponse<List<PlayerFieldingScorecardResponse>> getFieldingScorecardByMatch(
            @PathVariable Long matchId
    ) {
        return ApiResponse.success(
                scorecardService.getFieldingScorecardByMatch(matchId)
        );
    }

    /*
     * =========================================
     * INNINGS SCORECARD
     * =========================================
     */

    @GetMapping("/innings/{inningsId}/batting")
    public ApiResponse<List<PlayerBattingScorecardResponse>> getBattingScorecardByInnings(
            @PathVariable Long inningsId
    ) {
        return ApiResponse.success(
                scorecardService.getBattingScorecardByInnings(inningsId)
        );
    }

    @GetMapping("/innings/{inningsId}/bowling")
    public ApiResponse<List<PlayerBowlingScorecardResponse>> getBowlingScorecardByInnings(
            @PathVariable Long inningsId
    ) {
        return ApiResponse.success(
                scorecardService.getBowlingScorecardByInnings(inningsId)
        );
    }

    @GetMapping("/innings/{inningsId}/fielding")
    public ApiResponse<List<PlayerFieldingScorecardResponse>> getFieldingScorecardByInnings(
            @PathVariable Long inningsId
    ) {
        return ApiResponse.success(
                scorecardService.getFieldingScorecardByInnings(inningsId)
        );
    }
}