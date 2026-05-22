package com.scorestream.match.service;

import com.scorestream.match.dto.response.MatchStateResponse;

public interface MatchStateService {

    MatchStateResponse getMatchState(Long matchId);

    void initializeMatchState(Long matchId);
}