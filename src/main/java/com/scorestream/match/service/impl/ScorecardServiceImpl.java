package com.scorestream.match.service.impl;

import com.scorestream.match.dto.response.PlayerBattingScorecardResponse;
import com.scorestream.match.dto.response.PlayerBowlingScorecardResponse;
import com.scorestream.match.dto.response.PlayerFieldingScorecardResponse;
import com.scorestream.match.exception.ExceptionFactory;
import com.scorestream.match.mapper.PlayerBattingScorecardMapper;
import com.scorestream.match.mapper.PlayerBowlingScorecardMapper;
import com.scorestream.match.mapper.PlayerFieldingScorecardMapper;
import com.scorestream.match.repository.InningsRepository;
import com.scorestream.match.repository.MatchRepository;
import com.scorestream.match.repository.PlayerBattingScorecardRepository;
import com.scorestream.match.repository.PlayerBowlingScorecardRepository;
import com.scorestream.match.repository.PlayerFieldingScorecardRepository;
import com.scorestream.match.service.ScorecardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ScorecardServiceImpl implements ScorecardService {

    private final MatchRepository matchRepository;
    private final InningsRepository inningsRepository;

    private final PlayerBattingScorecardRepository battingScorecardRepository;
    private final PlayerBowlingScorecardRepository bowlingScorecardRepository;
    private final PlayerFieldingScorecardRepository fieldingScorecardRepository;

    private final PlayerBattingScorecardMapper battingScorecardMapper;
    private final PlayerBowlingScorecardMapper bowlingScorecardMapper;
    private final PlayerFieldingScorecardMapper fieldingScorecardMapper;

    @Override
    public List<PlayerBattingScorecardResponse> getBattingScorecardByInnings(
            Long inningsId
    ) {
        validateInningsExists(inningsId);

        return battingScorecardRepository
                .findByInnings_IdOrderByBatterNameAsc(inningsId)
                .stream()
                .map(battingScorecardMapper::toResponse)
                .toList();
    }

    @Override
    public List<PlayerBowlingScorecardResponse> getBowlingScorecardByInnings(
            Long inningsId
    ) {
        validateInningsExists(inningsId);

        return bowlingScorecardRepository
                .findByInnings_IdOrderByBowlerNameAsc(inningsId)
                .stream()
                .map(bowlingScorecardMapper::toResponse)
                .toList();
    }

    @Override
    public List<PlayerFieldingScorecardResponse> getFieldingScorecardByInnings(
            Long inningsId
    ) {
        validateInningsExists(inningsId);

        return fieldingScorecardRepository
                .findByInnings_IdOrderByFielderNameAsc(inningsId)
                .stream()
                .map(fieldingScorecardMapper::toResponse)
                .toList();
    }

    @Override
    public List<PlayerBattingScorecardResponse> getBattingScorecardByMatch(
            Long matchId
    ) {
        validateMatchExists(matchId);

        return battingScorecardRepository
                .findByMatch_Id(matchId)
                .stream()
                .map(battingScorecardMapper::toResponse)
                .toList();
    }

    @Override
    public List<PlayerBowlingScorecardResponse> getBowlingScorecardByMatch(
            Long matchId
    ) {
        validateMatchExists(matchId);

        return bowlingScorecardRepository
                .findByMatch_Id(matchId)
                .stream()
                .map(bowlingScorecardMapper::toResponse)
                .toList();
    }

    @Override
    public List<PlayerFieldingScorecardResponse> getFieldingScorecardByMatch(
            Long matchId
    ) {
        validateMatchExists(matchId);

        return fieldingScorecardRepository
                .findByMatch_IdOrderByFielderNameAsc(matchId)
                .stream()
                .map(fieldingScorecardMapper::toResponse)
                .toList();
    }

    private void validateMatchExists(Long matchId) {
        if (!matchRepository.existsById(matchId)) {
            throw ExceptionFactory.matchNotFound();
        }
    }

    private void validateInningsExists(Long inningsId) {
        if (!inningsRepository.existsById(inningsId)) {
            throw ExceptionFactory.inningsNotFound();
        }
    }
}