package com.scorestream.match.controller;

import com.scorestream.match.constant.api.ApiPaths;
import com.scorestream.match.constant.message.SuccessMessages;
import com.scorestream.match.dto.request.CreateReviewEventRequest;
import com.scorestream.match.dto.response.ApiResponse;
import com.scorestream.match.dto.response.ReviewEventResponse;
import com.scorestream.match.service.ReviewEventService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(ApiPaths.MATCH_REVIEWS)
@RequiredArgsConstructor
public class ReviewEventController {

    private final ReviewEventService reviewEventService;

    @PostMapping
    public ApiResponse<ReviewEventResponse> createReviewEvent(
            @PathVariable Long matchId,
            @Valid @RequestBody CreateReviewEventRequest request
    ) {
        return ApiResponse.success(
                reviewEventService.createReviewEvent(matchId, request),
                SuccessMessages.REVIEW_EVENT_CREATED
        );
    }

    @GetMapping
    public ApiResponse<List<ReviewEventResponse>> getMatchReviews(
            @PathVariable Long matchId
    ) {
        return ApiResponse.success(
                reviewEventService.getMatchReviews(matchId)
        );
    }

    @GetMapping("/innings/{inningsId}")
    public ApiResponse<List<ReviewEventResponse>> getInningsReviews(
            @PathVariable Long inningsId
    ) {
        return ApiResponse.success(
                reviewEventService.getInningsReviews(inningsId)
        );
    }

    @GetMapping("/team/{teamId}")
    public ApiResponse<List<ReviewEventResponse>> getTeamReviews(
            @PathVariable Long matchId,
            @PathVariable Long teamId
    ) {
        return ApiResponse.success(
                reviewEventService.getTeamReviews(matchId, teamId)
        );
    }

    @PatchMapping("/{reviewEventId}/deactivate")
    public ApiResponse<Void> deactivateReviewEvent(
            @PathVariable Long reviewEventId
    ) {
        reviewEventService.deactivateReviewEvent(reviewEventId);

        return ApiResponse.success(
                null,
                SuccessMessages.REVIEW_EVENT_DEACTIVATED
        );
    }
}