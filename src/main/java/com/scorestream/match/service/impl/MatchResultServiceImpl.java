package com.scorestream.match.service.impl;

import com.scorestream.match.client.response.TeamClientResponse;
import com.scorestream.match.constant.message.ValidationMessages;
import com.scorestream.match.dto.request.CompleteMatchRequest;
import com.scorestream.match.dto.response.MatchResultResponse;
import com.scorestream.match.entity.Innings;
import com.scorestream.match.entity.Match;
import com.scorestream.match.entity.MatchResult;
import com.scorestream.match.entity.MatchState;
import com.scorestream.match.enums.InningsStatus;
import com.scorestream.match.enums.ResultType;
import com.scorestream.match.exception.BadRequestException;
import com.scorestream.match.exception.ExceptionFactory;
import com.scorestream.match.external.TeamLookupService;
import com.scorestream.match.mapper.MatchResultMapper;
import com.scorestream.match.repository.InningsRepository;
import com.scorestream.match.repository.MatchRepository;
import com.scorestream.match.repository.MatchResultRepository;
import com.scorestream.match.repository.MatchStateRepository;
import com.scorestream.match.service.MatchResultService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MatchResultServiceImpl implements MatchResultService {

    private final MatchRepository matchRepository;
    private final MatchResultRepository matchResultRepository;
    private final MatchStateRepository matchStateRepository;
    private final InningsRepository inningsRepository;

    private final MatchResultMapper matchResultMapper;
    private final TeamLookupService teamLookupService;

    @Override
    @Transactional
    public void completeMatch(Long matchId, CompleteMatchRequest request) {
        Match match = findMatchById(matchId);

        TeamClientResponse winnerTeam = resolveTeamIfPresent(request.winnerTeamId());
        TeamClientResponse loserTeam = resolveTeamIfPresent(request.loserTeamId());

        validateTeamBelongsToMatch(match, winnerTeam);
        validateTeamBelongsToMatch(match, loserTeam);
        validateWinnerAndLoser(winnerTeam, loserTeam);

        ResultType resultType = parseResultType(request.resultType());

        match.completeMatch(winnerTeam != null ? winnerTeam.id() : null, winnerTeam != null ? winnerTeam.name() : null, request.resultText());

        matchRepository.save(match);

        MatchResult matchResult = matchResultRepository.findByMatch_Id(matchId).orElse(MatchResult.builder().match(match).build());

        matchResult.updateResult(winnerTeam != null ? winnerTeam.id() : null, winnerTeam != null ? winnerTeam.name() : null, loserTeam != null ? loserTeam.id() : null, loserTeam != null ? loserTeam.name() : null, resultType, request.winMarginRuns(), request.winMarginWickets(), request.resultText(), request.shortResultText());

        matchResultRepository.save(matchResult);

        completeMatchStateIfPresent(matchId);
        completeActiveInningsIfPresent(matchId);
    }

    @Override
    public MatchResultResponse getMatchResult(Long matchId) {
        MatchResult matchResult = matchResultRepository.findByMatch_Id(matchId).orElseThrow(ExceptionFactory::matchResultNotFound);

        return matchResultMapper.toResponse(matchResult);
    }

    private Match findMatchById(Long matchId) {
        return matchRepository.findById(matchId).orElseThrow(ExceptionFactory::matchNotFound);
    }

    private TeamClientResponse resolveTeamIfPresent(Long teamId) {
        if (teamId == null) {
            return null;
        }

        return teamLookupService.getActiveTeam(teamId);
    }

    private void validateTeamBelongsToMatch(Match match, TeamClientResponse team) {
        if (team != null && !match.involvesTeam(team.id())) {
            throw ExceptionFactory.teamDoesNotBelongToMatch();
        }
    }

    private void validateWinnerAndLoser(TeamClientResponse winnerTeam, TeamClientResponse loserTeam) {
        if (winnerTeam != null && loserTeam != null && winnerTeam.id().equals(loserTeam.id())) {

            throw new BadRequestException(ValidationMessages.WINNER_AND_LOSER_CANNOT_BE_SAME);
        }
    }

    private ResultType parseResultType(String resultType) {
        if (resultType == null || resultType.isBlank()) {
            throw ExceptionFactory.resultTypeRequired();
        }

        try {
            return ResultType.valueOf(resultType.trim().toUpperCase());
        } catch (Exception exception) {
            throw new BadRequestException(ValidationMessages.INVALID_STATUS);
        }
    }

    private void completeMatchStateIfPresent(Long matchId) {
        Optional<MatchState> matchStateOptional = matchStateRepository.findByMatch_Id(matchId);

        if (matchStateOptional.isPresent()) {
            MatchState matchState = matchStateOptional.get();
            matchState.completeMatch();
            matchStateRepository.save(matchState);
        }
    }

    private void completeActiveInningsIfPresent(Long matchId) {
        inningsRepository.findFirstByMatch_IdAndStatusOrderByInningsNumberDesc(matchId, InningsStatus.IN_PROGRESS).ifPresent(this::completeInnings);
    }

    private void completeInnings(Innings innings) {
        innings.completeInnings();
        inningsRepository.save(innings);
    }
}