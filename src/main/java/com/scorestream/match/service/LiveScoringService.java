package com.scorestream.match.service;

import com.scorestream.match.dto.request.CompleteMatchRequest;
import com.scorestream.match.dto.request.RecordBallRequest;
import com.scorestream.match.dto.request.SyncPlayersRequest;

public interface LiveScoringService {

    void syncPlayers(Long matchId, SyncPlayersRequest request);

    void recordBall(Long matchId, RecordBallRequest request);

    void undoLastBall(Long matchId);

}