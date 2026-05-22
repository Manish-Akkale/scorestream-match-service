package com.scorestream.match.service;

import com.scorestream.match.dto.request.TossRequest;

public interface TossService {

    void recordToss(Long matchId, TossRequest request);
}