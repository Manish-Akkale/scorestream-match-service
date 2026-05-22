package com.scorestream.match.controller;

import com.scorestream.match.constant.api.ApiPaths;
import com.scorestream.match.dto.response.ApiResponse;
import com.scorestream.match.dto.response.PartnershipResponse;
import com.scorestream.match.service.PartnershipService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(ApiPaths.MATCH_PARTNERSHIPS)
@RequiredArgsConstructor
public class PartnershipController {

    private final PartnershipService partnershipService;

    @GetMapping
    public ApiResponse<List<PartnershipResponse>> getMatchPartnerships(
            @PathVariable Long matchId
    ) {
        return ApiResponse.success(
                partnershipService.getMatchPartnerships(matchId)
        );
    }

    @GetMapping("/innings/{inningsId}")
    public ApiResponse<List<PartnershipResponse>> getInningsPartnerships(
            @PathVariable Long inningsId
    ) {
        return ApiResponse.success(
                partnershipService.getInningsPartnerships(inningsId)
        );
    }

    @GetMapping("/innings/{inningsId}/current")
    public ApiResponse<PartnershipResponse> getCurrentPartnership(
            @PathVariable Long inningsId
    ) {
        return ApiResponse.success(
                partnershipService.getCurrentPartnership(inningsId)
        );
    }
}