package com.scorestream.match.controller;

import com.scorestream.match.constant.api.ApiPaths;
import com.scorestream.match.constant.message.SuccessMessages;
import com.scorestream.match.dto.request.CreatePowerplayRequest;
import com.scorestream.match.dto.response.ApiResponse;
import com.scorestream.match.dto.response.PowerplayResponse;
import com.scorestream.match.service.PowerplayService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(ApiPaths.MATCH_POWERPLAYS)
@RequiredArgsConstructor
public class PowerplayController {

    private final PowerplayService powerplayService;

    @PostMapping
    public ApiResponse<PowerplayResponse> createPowerplay(
            @PathVariable Long matchId,
            @Valid @RequestBody CreatePowerplayRequest request
    ) {
        return ApiResponse.success(
                powerplayService.createPowerplay(matchId, request),
                SuccessMessages.POWERPLAY_CREATED
        );
    }

    @GetMapping
    public ApiResponse<List<PowerplayResponse>> getMatchPowerplays(
            @PathVariable Long matchId
    ) {
        return ApiResponse.success(
                powerplayService.getMatchPowerplays(matchId)
        );
    }

    @GetMapping("/innings/{inningsId}")
    public ApiResponse<List<PowerplayResponse>> getInningsPowerplays(
            @PathVariable Long inningsId
    ) {
        return ApiResponse.success(
                powerplayService.getInningsPowerplays(inningsId)
        );
    }

    @PatchMapping("/{powerplayId}/deactivate")
    public ApiResponse<Void> deactivatePowerplay(
            @PathVariable Long powerplayId
    ) {
        powerplayService.deactivatePowerplay(powerplayId);

        return ApiResponse.success(
                null,
                SuccessMessages.POWERPLAY_DEACTIVATED
        );
    }
}