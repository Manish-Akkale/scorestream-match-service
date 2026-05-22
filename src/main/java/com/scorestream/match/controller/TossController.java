package com.scorestream.match.controller;

import com.scorestream.match.constant.api.ApiPaths;
import com.scorestream.match.constant.message.SuccessMessages;
import com.scorestream.match.dto.request.TossRequest;
import com.scorestream.match.dto.response.ApiResponse;
import com.scorestream.match.service.TossService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(ApiPaths.MATCH_TOSS)
@RequiredArgsConstructor
public class TossController {

    private final TossService tossService;

    @PostMapping
    public ApiResponse<Void> recordToss(@PathVariable Long matchId, @Valid @RequestBody TossRequest request) {
        tossService.recordToss(matchId, request);

        return ApiResponse.success(null, SuccessMessages.TOSS_RECORDED);
    }
}