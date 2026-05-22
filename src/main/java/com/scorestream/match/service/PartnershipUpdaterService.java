package com.scorestream.match.service;

import com.scorestream.match.entity.BallEvent;
import com.scorestream.match.entity.Innings;

public interface PartnershipUpdaterService {

    void initializePartnership(
            Innings innings,
            BallEvent ballEvent
    );

    void updatePartnershipForBall(
            Innings innings,
            BallEvent ballEvent
    );
}