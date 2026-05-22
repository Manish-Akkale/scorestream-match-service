package com.scorestream.match.controller;

import com.scorestream.match.constant.api.ApiPaths;
import com.scorestream.match.constant.message.SuccessMessages;
import com.scorestream.match.dto.request.RecordBallRequest;
import com.scorestream.match.dto.request.SyncPlayersRequest;
import com.scorestream.match.dto.response.ApiResponse;
import com.scorestream.match.service.LiveScoringService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(ApiPaths.MATCH_SCORING)
@RequiredArgsConstructor
public class LiveScoringController {

    private final LiveScoringService liveScoringService;

    @PatchMapping("/sync-players")
    public ApiResponse<Void> syncPlayers(@PathVariable Long matchId, @Valid @RequestBody SyncPlayersRequest request) {
        liveScoringService.syncPlayers(matchId, request);

        return ApiResponse.success(null, SuccessMessages.PLAYERS_SYNCED);
    }

    @PostMapping("/ball")
    public ApiResponse<Void> recordBall(@PathVariable Long matchId, @Valid @RequestBody RecordBallRequest request) {
        liveScoringService.recordBall(matchId, request);

        return ApiResponse.success(null, SuccessMessages.BALL_RECORDED);
    }

    @DeleteMapping("/ball/undo")
    public ApiResponse<Void> undoLastBall(@PathVariable Long matchId) {
        liveScoringService.undoLastBall(matchId);

        return ApiResponse.success(null, SuccessMessages.BALL_UNDONE);
    }
}