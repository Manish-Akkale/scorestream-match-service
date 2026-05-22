package com.scorestream.match.service;

import com.scorestream.match.dto.response.InningsResponse;

import java.util.List;

public interface InningsService {

    InningsResponse startInnings(Long matchId, Long battingTeamId, Long bowlingTeamId);

    InningsResponse getInningsById(Long inningsId);

    List<InningsResponse> getMatchInnings(Long matchId);

    void completeInnings(Long inningsId);
}