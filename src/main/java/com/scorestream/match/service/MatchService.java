package com.scorestream.match.service;

import com.scorestream.match.dto.request.CreateMatchRequest;
import com.scorestream.match.dto.request.UpdateMatchRequest;
import com.scorestream.match.dto.request.UpdateMatchStatusRequest;
import com.scorestream.match.dto.response.MatchResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface MatchService {

    MatchResponse createMatch(CreateMatchRequest request);

    MatchResponse getMatchById(Long id);

    Page<MatchResponse> getAllMatches(Pageable pageable);

    MatchResponse updateMatch(Long id, UpdateMatchRequest request);

    void updateMatchStatus(Long id, UpdateMatchStatusRequest request);
}