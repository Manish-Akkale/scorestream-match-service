package com.scorestream.match.service;

import com.scorestream.match.dto.request.CreatePowerplayRequest;
import com.scorestream.match.dto.response.PowerplayResponse;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface PowerplayService {
    @Transactional
    PowerplayResponse createPowerplay(Long matchId, CreatePowerplayRequest request);

    List<PowerplayResponse> getMatchPowerplays(Long matchId);

    List<PowerplayResponse> getInningsPowerplays(Long inningsId);

    @Transactional
    void deactivatePowerplay(Long powerplayId);
}