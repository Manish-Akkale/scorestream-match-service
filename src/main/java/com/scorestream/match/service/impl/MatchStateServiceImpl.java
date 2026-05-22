package com.scorestream.match.service.impl;

import com.scorestream.match.dto.response.MatchStateResponse;
import com.scorestream.match.entity.Match;
import com.scorestream.match.entity.MatchState;
import com.scorestream.match.enums.MatchPhase;
import com.scorestream.match.exception.BadRequestException;
import com.scorestream.match.exception.ExceptionFactory;
import com.scorestream.match.mapper.MatchStateMapper;
import com.scorestream.match.repository.MatchRepository;
import com.scorestream.match.repository.MatchStateRepository;
import com.scorestream.match.service.MatchStateService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MatchStateServiceImpl implements MatchStateService {

    private final MatchRepository matchRepository;
    private final MatchStateRepository matchStateRepository;
    private final MatchStateMapper matchStateMapper;

    @Override
    public MatchStateResponse getMatchState(Long matchId) {
        MatchState matchState = matchStateRepository.findByMatch_Id(matchId).orElseThrow(ExceptionFactory::matchStateNotFound);

        return matchStateMapper.toResponse(matchState);
    }

    @Override
    @Transactional
    public void initializeMatchState(Long matchId) {
        Match match = findMatchById(matchId);

        validateMatchStateNotExists(matchId);

        MatchState matchState = MatchState.builder().match(match).phase(MatchPhase.NOT_STARTED).currentOver(0).currentBall(0).totalRuns(0).totalWickets(0).active(true).build();

        matchStateRepository.save(matchState);
    }

    private Match findMatchById(Long matchId) {
        return matchRepository.findById(matchId).orElseThrow(ExceptionFactory::matchNotFound);
    }

    private void validateMatchStateNotExists(Long matchId) {
        if (matchStateRepository.existsByMatch_Id(matchId)) {
            throw new BadRequestException("Match state already initialized");
        }
    }
}