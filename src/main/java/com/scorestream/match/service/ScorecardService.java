package com.scorestream.match.service;

import com.scorestream.match.dto.response.PlayerBattingScorecardResponse;
import com.scorestream.match.dto.response.PlayerBowlingScorecardResponse;
import com.scorestream.match.dto.response.PlayerFieldingScorecardResponse;

import java.util.List;

public interface ScorecardService {


    List<PlayerBattingScorecardResponse> getBattingScorecardByInnings(Long inningsId);

    List<PlayerBowlingScorecardResponse> getBowlingScorecardByInnings(Long inningsId);

    List<PlayerFieldingScorecardResponse> getFieldingScorecardByInnings(Long inningsId);

    List<PlayerBattingScorecardResponse> getBattingScorecardByMatch(Long matchId);

    List<PlayerBowlingScorecardResponse> getBowlingScorecardByMatch(Long matchId);

    List<PlayerFieldingScorecardResponse> getFieldingScorecardByMatch(Long matchId);
}
