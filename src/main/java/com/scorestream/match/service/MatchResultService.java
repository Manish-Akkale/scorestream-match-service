package com.scorestream.match.service;

import com.scorestream.match.dto.request.CompleteMatchRequest;
import com.scorestream.match.dto.response.MatchResultResponse;

public interface MatchResultService {

    void completeMatch(Long matchId, CompleteMatchRequest request);

    MatchResultResponse getMatchResult(Long matchId);
}