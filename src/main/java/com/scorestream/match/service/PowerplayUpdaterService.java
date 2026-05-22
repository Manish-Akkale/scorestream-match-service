package com.scorestream.match.service;

import com.scorestream.match.entity.BallEvent;
import com.scorestream.match.entity.Innings;

public interface PowerplayUpdaterService {

    void updatePowerplayForBall(
            Innings innings,
            BallEvent ballEvent
    );
}