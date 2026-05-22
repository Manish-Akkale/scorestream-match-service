package com.scorestream.match.service;

import com.scorestream.match.dto.request.AssignMatchOfficialsRequest;

public interface MatchOfficialService {

    void assignOfficials(
            Long matchId,
            AssignMatchOfficialsRequest request
    );
}