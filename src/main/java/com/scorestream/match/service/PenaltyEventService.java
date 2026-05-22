package com.scorestream.match.service;

import com.scorestream.match.dto.request.CreatePenaltyEventRequest;
import com.scorestream.match.dto.response.PenaltyEventResponse;

import java.util.List;

public interface PenaltyEventService {

    PenaltyEventResponse createPenaltyEvent(Long matchId, CreatePenaltyEventRequest request);

    List<PenaltyEventResponse> getMatchPenalties(Long matchId);

    List<PenaltyEventResponse> getInningsPenalties(Long inningsId);

    List<PenaltyEventResponse> getTeamPenalties(Long matchId, Long teamId);

    void deactivatePenaltyEvent(Long penaltyEventId);
}