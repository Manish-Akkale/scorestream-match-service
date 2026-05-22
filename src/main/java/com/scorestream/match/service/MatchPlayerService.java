package com.scorestream.match.service;

import com.scorestream.match.dto.request.AnnouncePlayingXiRequest;
import com.scorestream.match.dto.request.AssignCaptainRequest;
import com.scorestream.match.dto.request.AssignMatchPlayersRequest;
import com.scorestream.match.dto.request.AssignWicketKeeperRequest;
import com.scorestream.match.dto.response.MatchPlayerResponse;

import java.util.List;

public interface MatchPlayerService {

    void assignPlayers(Long matchId, AssignMatchPlayersRequest request);

    void announcePlayingXi(Long matchId, AnnouncePlayingXiRequest request);

    void assignCaptain(Long matchId, AssignCaptainRequest request);

    void assignWicketKeeper(Long matchId, AssignWicketKeeperRequest request);

    List<MatchPlayerResponse> getMatchPlayers(Long matchId);

    List<MatchPlayerResponse> getTeamPlayers(Long matchId, Long teamId);

    List<MatchPlayerResponse> getPlayingXi(Long matchId, Long teamId);
}