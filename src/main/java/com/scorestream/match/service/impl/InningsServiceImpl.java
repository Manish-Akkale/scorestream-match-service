package com.scorestream.match.service.impl;

import com.scorestream.match.client.response.TeamClientResponse;
import com.scorestream.match.constant.message.ValidationMessages;
import com.scorestream.match.dto.response.InningsResponse;
import com.scorestream.match.entity.Innings;
import com.scorestream.match.entity.Match;
import com.scorestream.match.enums.InningsStatus;
import com.scorestream.match.exception.BadRequestException;
import com.scorestream.match.exception.ExceptionFactory;
import com.scorestream.match.external.TeamLookupService;
import com.scorestream.match.mapper.InningsMapper;
import com.scorestream.match.repository.InningsRepository;
import com.scorestream.match.repository.MatchRepository;
import com.scorestream.match.service.InningsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class InningsServiceImpl implements InningsService {

    private final MatchRepository matchRepository;
    private final InningsRepository inningsRepository;
    private final InningsMapper inningsMapper;
    private final TeamLookupService teamLookupService;

    @Override
    @Transactional
    public InningsResponse startInnings(Long matchId, Long battingTeamId, Long bowlingTeamId) {
        Match match = findMatchById(matchId);

        validateMatchIsActive(match);
        validateDifferentTeams(battingTeamId, bowlingTeamId);
        validateTeamBelongsToMatch(match, battingTeamId);
        validateTeamBelongsToMatch(match, bowlingTeamId);
        validateNoInningsInProgress(matchId);

        TeamClientResponse battingTeam = teamLookupService.getActiveTeam(battingTeamId);

        TeamClientResponse bowlingTeam = teamLookupService.getActiveTeam(bowlingTeamId);

        Integer nextInningsNumber = getNextInningsNumber(matchId);

        Innings innings = Innings.builder().match(match).inningsNumber(nextInningsNumber).battingTeamId(battingTeam.id()).battingTeamName(battingTeam.name()).bowlingTeamId(bowlingTeam.id()).bowlingTeamName(bowlingTeam.name()).status(InningsStatus.IN_PROGRESS).runs(0).wickets(0).overs(0).balls(0).build();

        Innings savedInnings = inningsRepository.save(innings);
        return inningsMapper.toResponse(savedInnings);
    }

    @Override
    public InningsResponse getInningsById(Long inningsId) {
        Innings innings = findInningsById(inningsId);
        return inningsMapper.toResponse(innings);
    }

    @Override
    public List<InningsResponse> getMatchInnings(Long matchId) {
        Match match = findMatchById(matchId);

        return inningsRepository.findByMatch_IdOrderByInningsNumberAsc(match.getId()).stream().map(inningsMapper::toResponse).toList();
    }

    @Override
    @Transactional
    public void completeInnings(Long inningsId) {
        Innings innings = findInningsById(inningsId);

        if (innings.isCompleted()) {
            throw new BadRequestException(ValidationMessages.INNINGS_ALREADY_COMPLETED);
        }

        innings.completeInnings();
        inningsRepository.save(innings);
    }

    private Match findMatchById(Long matchId) {
        return matchRepository.findById(matchId).orElseThrow(ExceptionFactory::matchNotFound);
    }

    private Innings findInningsById(Long inningsId) {
        return inningsRepository.findById(inningsId).orElseThrow(ExceptionFactory::inningsNotFound);
    }

    private void validateMatchIsActive(Match match) {
        if (!match.getActive()) {
            throw new BadRequestException(ValidationMessages.MATCH_NOT_ACTIVE);
        }
    }

    private void validateDifferentTeams(Long battingTeamId, Long bowlingTeamId) {
        if (battingTeamId == null || bowlingTeamId == null) {
            throw new BadRequestException(ValidationMessages.INVALID_BATTING_BOWLING_TEAM);
        }

        if (battingTeamId.equals(bowlingTeamId)) {
            throw new BadRequestException(ValidationMessages.INVALID_BATTING_BOWLING_TEAM);
        }
    }

    private void validateTeamBelongsToMatch(Match match, Long teamId) {
        if (!match.involvesTeam(teamId)) {
            throw ExceptionFactory.teamDoesNotBelongToMatch();
        }
    }

    private void validateNoInningsInProgress(Long matchId) {
        boolean inningsInProgress = !inningsRepository.findByMatch_IdAndStatus(matchId, InningsStatus.IN_PROGRESS).isEmpty();

        if (inningsInProgress) {
            throw new BadRequestException(ValidationMessages.INNINGS_ALREADY_IN_PROGRESS);
        }
    }

    private Integer getNextInningsNumber(Long matchId) {
        List<Innings> inningsList = inningsRepository.findByMatch_IdOrderByInningsNumberAsc(matchId);

        return inningsList.size() + 1;
    }
}