package com.scorestream.match.service;

import com.scorestream.match.dto.request.CreateMatchAwardRequest;
import com.scorestream.match.dto.request.UpdateMatchAwardRequest;
import com.scorestream.match.dto.response.MatchAwardResponse;

import java.util.List;

public interface MatchAwardService {

    MatchAwardResponse createAward(
            Long matchId,
            CreateMatchAwardRequest request
    );

    MatchAwardResponse updateAward(
            Long awardId,
            UpdateMatchAwardRequest request
    );

    List<MatchAwardResponse> getMatchAwards(
            Long matchId
    );

    MatchAwardResponse getAwardById(
            Long awardId
    );

    void deactivateAward(
            Long awardId
    );

    void activateAward(
            Long awardId
    );
}