package com.scorestream.match.service;

import com.scorestream.match.entity.BallEvent;
import com.scorestream.match.entity.Innings;
import com.scorestream.match.entity.MatchPlayer;

public interface ScorecardUpdaterService {

    void updateScorecardsForBall(
            Innings innings,
            BallEvent ballEvent
    );

    void initializePlayerScorecards(
            Innings innings,
            MatchPlayer batterOne,
            MatchPlayer batterTwo,
            MatchPlayer bowler
    );
}