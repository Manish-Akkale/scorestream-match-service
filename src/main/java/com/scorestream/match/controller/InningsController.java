package com.scorestream.match.controller;

import com.scorestream.match.constant.api.ApiPaths;
import com.scorestream.match.constant.message.SuccessMessages;
import com.scorestream.match.dto.request.StartInningsRequest;
import com.scorestream.match.dto.response.ApiResponse;
import com.scorestream.match.dto.response.InningsResponse;
import com.scorestream.match.service.InningsService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(ApiPaths.MATCH_INNINGS)
@RequiredArgsConstructor
public class InningsController {

    private final InningsService inningsService;

    @PostMapping
    public ApiResponse<InningsResponse> startInnings(@PathVariable Long matchId, @Valid @RequestBody StartInningsRequest request) {
        return ApiResponse.success(inningsService.startInnings(matchId, request.battingTeamId(), request.bowlingTeamId()), SuccessMessages.INNINGS_STARTED);
    }

    @GetMapping
    public ApiResponse<List<InningsResponse>> getMatchInnings(@PathVariable Long matchId) {
        return ApiResponse.success(inningsService.getMatchInnings(matchId));
    }

    @GetMapping("/{inningsId}")
    public ApiResponse<InningsResponse> getInningsById(@PathVariable Long inningsId) {
        return ApiResponse.success(inningsService.getInningsById(inningsId));
    }

    @PatchMapping("/{inningsId}/complete")
    public ApiResponse<Void> completeInnings(@PathVariable Long inningsId) {
        inningsService.completeInnings(inningsId);

        return ApiResponse.success(null, SuccessMessages.INNINGS_COMPLETED);
    }
}