package com.scorestream.match.service;

import com.scorestream.match.dto.request.CreateSuperOverRequest;
import com.scorestream.match.dto.request.DeclareSuperOverWinnerRequest;
import com.scorestream.match.dto.response.SuperOverResponse;

import java.util.List;

public interface SuperOverService {

    SuperOverResponse createSuperOver(
            Long matchId,
            CreateSuperOverRequest request
    );

    SuperOverResponse getSuperOverByNumber(
            Long matchId,
            Integer superOverNumber
    );

    List<SuperOverResponse> getMatchSuperOvers(
            Long matchId
    );

    void declareWinner(
            Long matchId,
            Integer superOverNumber,
            DeclareSuperOverWinnerRequest request
    );

    void deactivateSuperOver(
            Long superOverId
    );
}