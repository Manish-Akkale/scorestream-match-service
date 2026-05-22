package com.scorestream.match.controller;

import com.scorestream.match.constant.api.ApiPaths;
import com.scorestream.match.constant.message.SuccessMessages;
import com.scorestream.match.dto.request.CreateMatchRequest;
import com.scorestream.match.dto.request.UpdateMatchRequest;
import com.scorestream.match.dto.request.UpdateMatchStatusRequest;
import com.scorestream.match.dto.response.ApiResponse;
import com.scorestream.match.dto.response.MatchResponse;
import com.scorestream.match.service.MatchService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(ApiPaths.MATCHES)
@RequiredArgsConstructor
public class MatchController {

    private final MatchService matchService;

    @PostMapping
    public ApiResponse<MatchResponse> createMatch(@Valid @RequestBody CreateMatchRequest request) {
        return ApiResponse.success(matchService.createMatch(request), SuccessMessages.CREATED);
    }

    @GetMapping(ApiPaths.ID)
    public ApiResponse<MatchResponse> getMatchById(@PathVariable Long id) {
        return ApiResponse.success(matchService.getMatchById(id));
    }

    @GetMapping
    public ApiResponse<Page<MatchResponse>> getAllMatches(Pageable pageable) {
        return ApiResponse.success(matchService.getAllMatches(pageable));
    }

    @PutMapping(ApiPaths.ID)
    public ApiResponse<MatchResponse> updateMatch(@PathVariable Long id, @Valid @RequestBody UpdateMatchRequest request) {
        return ApiResponse.success(matchService.updateMatch(id, request), SuccessMessages.UPDATED);
    }

    @PatchMapping(ApiPaths.STATUS)
    public ApiResponse<Void> updateMatchStatus(@PathVariable Long id, @Valid @RequestBody UpdateMatchStatusRequest request) {
        matchService.updateMatchStatus(id, request);

        return ApiResponse.success(null, SuccessMessages.UPDATED);
    }
}