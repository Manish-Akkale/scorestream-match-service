package com.scorestream.match.service;

import com.scorestream.match.dto.request.CreateReviewEventRequest;
import com.scorestream.match.dto.response.ReviewEventResponse;

import java.util.List;

public interface ReviewEventService {

    ReviewEventResponse createReviewEvent(
            Long matchId,
            CreateReviewEventRequest request
    );

    List<ReviewEventResponse> getMatchReviews(Long matchId);

    List<ReviewEventResponse> getInningsReviews(Long inningsId);

    List<ReviewEventResponse> getTeamReviews(
            Long matchId,
            Long teamId
    );

    void deactivateReviewEvent(Long reviewEventId);
}