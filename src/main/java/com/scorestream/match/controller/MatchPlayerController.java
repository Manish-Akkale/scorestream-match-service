package com.scorestream.match.controller;

import com.scorestream.match.constant.api.ApiPaths;
import com.scorestream.match.constant.message.SuccessMessages;
import com.scorestream.match.dto.request.AnnouncePlayingXiRequest;
import com.scorestream.match.dto.request.AssignCaptainRequest;
import com.scorestream.match.dto.request.AssignMatchPlayersRequest;
import com.scorestream.match.dto.request.AssignWicketKeeperRequest;
import com.scorestream.match.dto.response.ApiResponse;
import com.scorestream.match.dto.response.MatchPlayerResponse;
import com.scorestream.match.service.MatchPlayerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(ApiPaths.MATCH_PLAYERS)
@RequiredArgsConstructor
public class MatchPlayerController {

    private final MatchPlayerService matchPlayerService;

    @PostMapping
    public ApiResponse<Void> assignPlayers(@PathVariable Long matchId, @Valid @RequestBody AssignMatchPlayersRequest request) {
        matchPlayerService.assignPlayers(matchId, request);

        return ApiResponse.success(null, SuccessMessages.MATCH_PLAYERS_ASSIGNED);
    }

    @PostMapping(ApiPaths.PLAYING_XI)
    public ApiResponse<Void> announcePlayingXi(@PathVariable Long matchId, @Valid @RequestBody AnnouncePlayingXiRequest request) {
        matchPlayerService.announcePlayingXi(matchId, request);

        return ApiResponse.success(null, SuccessMessages.PLAYING_XI_ANNOUNCED);
    }

    @PatchMapping(ApiPaths.CAPTAIN)
    public ApiResponse<Void> assignCaptain(@PathVariable Long matchId, @Valid @RequestBody AssignCaptainRequest request) {
        matchPlayerService.assignCaptain(matchId, request);

        return ApiResponse.success(null, SuccessMessages.CAPTAIN_ASSIGNED);
    }

    @PatchMapping(ApiPaths.WICKET_KEEPER)
    public ApiResponse<Void> assignWicketKeeper(@PathVariable Long matchId, @Valid @RequestBody AssignWicketKeeperRequest request) {
        matchPlayerService.assignWicketKeeper(matchId, request);

        return ApiResponse.success(null, SuccessMessages.WICKET_KEEPER_ASSIGNED);
    }

    @GetMapping
    public ApiResponse<List<MatchPlayerResponse>> getMatchPlayers(@PathVariable Long matchId) {
        return ApiResponse.success(matchPlayerService.getMatchPlayers(matchId));
    }

    @GetMapping(ApiPaths.TEAM)
    public ApiResponse<List<MatchPlayerResponse>> getTeamPlayers(@PathVariable Long matchId, @PathVariable Long teamId) {
        return ApiResponse.success(matchPlayerService.getTeamPlayers(matchId, teamId));
    }

    @GetMapping(ApiPaths.PLAYING_XI_TEAM)
    public ApiResponse<List<MatchPlayerResponse>> getPlayingXi(@PathVariable Long matchId, @PathVariable Long teamId) {
        return ApiResponse.success(matchPlayerService.getPlayingXi(matchId, teamId));
    }
}