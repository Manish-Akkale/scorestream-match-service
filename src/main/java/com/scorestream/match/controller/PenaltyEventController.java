package com.scorestream.match.controller;

import com.scorestream.match.constant.api.ApiPaths;
import com.scorestream.match.constant.message.SuccessMessages;
import com.scorestream.match.dto.request.CreatePenaltyEventRequest;
import com.scorestream.match.dto.response.ApiResponse;
import com.scorestream.match.dto.response.PenaltyEventResponse;
import com.scorestream.match.service.PenaltyEventService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(ApiPaths.MATCH_PENALTIES)
@RequiredArgsConstructor
public class PenaltyEventController {

    private final PenaltyEventService penaltyEventService;

    @PostMapping
    public ApiResponse<PenaltyEventResponse> createPenaltyEvent(
            @PathVariable Long matchId,
            @Valid @RequestBody CreatePenaltyEventRequest request
    ) {
        return ApiResponse.success(
                penaltyEventService.createPenaltyEvent(matchId, request),
                SuccessMessages.PENALTY_EVENT_CREATED
        );
    }

    @GetMapping
    public ApiResponse<List<PenaltyEventResponse>> getMatchPenalties(
            @PathVariable Long matchId
    ) {
        return ApiResponse.success(
                penaltyEventService.getMatchPenalties(matchId)
        );
    }

    @GetMapping("/innings/{inningsId}")
    public ApiResponse<List<PenaltyEventResponse>> getInningsPenalties(
            @PathVariable Long inningsId
    ) {
        return ApiResponse.success(
                penaltyEventService.getInningsPenalties(inningsId)
        );
    }

    @GetMapping("/team/{teamId}")
    public ApiResponse<List<PenaltyEventResponse>> getTeamPenalties(
            @PathVariable Long matchId,
            @PathVariable Long teamId
    ) {
        return ApiResponse.success(
                penaltyEventService.getTeamPenalties(matchId, teamId)
        );
    }

    @PatchMapping("/{penaltyEventId}/deactivate")
    public ApiResponse<Void> deactivatePenaltyEvent(
            @PathVariable Long penaltyEventId
    ) {
        penaltyEventService.deactivatePenaltyEvent(penaltyEventId);

        return ApiResponse.success(
                null,
                SuccessMessages.PENALTY_EVENT_DEACTIVATED
        );
    }
}