package com.scorestream.match.service.impl;

import com.scorestream.match.client.response.TeamClientResponse;
import com.scorestream.match.constant.message.ValidationMessages;
import com.scorestream.match.dto.request.CreateSuperOverRequest;
import com.scorestream.match.dto.request.DeclareSuperOverWinnerRequest;
import com.scorestream.match.dto.response.SuperOverResponse;
import com.scorestream.match.entity.Innings;
import com.scorestream.match.entity.Match;
import com.scorestream.match.entity.SuperOver;
import com.scorestream.match.exception.BadRequestException;
import com.scorestream.match.exception.ExceptionFactory;
import com.scorestream.match.external.TeamLookupService;
import com.scorestream.match.mapper.SuperOverMapper;
import com.scorestream.match.repository.InningsRepository;
import com.scorestream.match.repository.MatchRepository;
import com.scorestream.match.repository.SuperOverRepository;
import com.scorestream.match.service.SuperOverService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SuperOverServiceImpl implements SuperOverService {

    private final MatchRepository matchRepository;
    private final InningsRepository inningsRepository;
    private final SuperOverRepository superOverRepository;

    private final SuperOverMapper superOverMapper;
    private final TeamLookupService teamLookupService;

    @Override
    @Transactional
    public SuperOverResponse createSuperOver(Long matchId, CreateSuperOverRequest request) {
        Match match = findMatchById(matchId);
        Innings innings = findInningsById(request.inningsId());

        validateInningsBelongsToMatch(innings, matchId);

        Integer superOverNumber = request.superOverNumber() != null ? request.superOverNumber() : getNextSuperOverNumber(matchId);

        validateDuplicateSuperOver(matchId, superOverNumber);

        SuperOver superOver = SuperOver.builder().match(match).innings(innings).battingTeamId(innings.getBattingTeamId()).battingTeamName(innings.getBattingTeamName()).bowlingTeamId(innings.getBowlingTeamId()).bowlingTeamName(innings.getBowlingTeamName()).superOverNumber(superOverNumber).runs(0).wickets(0).balls(0).build();

        SuperOver savedSuperOver = superOverRepository.save(superOver);

        return superOverMapper.toResponse(savedSuperOver);
    }

    @Override
    public SuperOverResponse getSuperOverByNumber(Long matchId, Integer superOverNumber) {
        SuperOver superOver = superOverRepository.findByMatch_IdAndSuperOverNumber(matchId, superOverNumber).orElseThrow(ExceptionFactory::superOverNotFound);

        return superOverMapper.toResponse(superOver);
    }

    @Override
    public List<SuperOverResponse> getMatchSuperOvers(Long matchId) {
        validateMatchExists(matchId);

        return superOverRepository.findByMatch_IdOrderBySuperOverNumberAsc(matchId).stream().map(superOverMapper::toResponse).toList();
    }

    @Override
    @Transactional
    public void declareWinner(Long matchId, Integer superOverNumber, DeclareSuperOverWinnerRequest request) {
        SuperOver superOver = superOverRepository.findByMatch_IdAndSuperOverNumber(matchId, superOverNumber).orElseThrow(ExceptionFactory::superOverNotFound);

        TeamClientResponse winnerTeam = teamLookupService.getActiveTeam(request.winnerTeamId());

        if (!superOver.getMatch().involvesTeam(winnerTeam.id())) {
            throw ExceptionFactory.teamDoesNotBelongToMatch();
        }

        superOver.declareWinner(winnerTeam.id(), winnerTeam.name(), request.resultText());

        superOverRepository.save(superOver);
    }

    @Override
    @Transactional
    public void deactivateSuperOver(Long superOverId) {
        SuperOver superOver = superOverRepository.findById(superOverId).orElseThrow(ExceptionFactory::superOverNotFound);

        superOver.deactivate();

        superOverRepository.save(superOver);
    }

    private Match findMatchById(Long matchId) {
        return matchRepository.findById(matchId).orElseThrow(ExceptionFactory::matchNotFound);
    }

    private Innings findInningsById(Long inningsId) {
        return inningsRepository.findById(inningsId).orElseThrow(ExceptionFactory::inningsNotFound);
    }

    private void validateMatchExists(Long matchId) {
        if (!matchRepository.existsById(matchId)) {
            throw ExceptionFactory.matchNotFound();
        }
    }

    private void validateInningsBelongsToMatch(Innings innings, Long matchId) {
        if (!innings.getMatch().getId().equals(matchId)) {
            throw new BadRequestException(ValidationMessages.INNINGS_DOES_NOT_BELONG_TO_MATCH);
        }
    }

    private void validateDuplicateSuperOver(Long matchId, Integer superOverNumber) {
        if (superOverRepository.existsByMatch_IdAndSuperOverNumber(matchId, superOverNumber)) {
            throw ExceptionFactory.duplicateSuperOver();
        }
    }

    private Integer getNextSuperOverNumber(Long matchId) {
        return superOverRepository.findFirstByMatch_IdAndActiveTrueOrderBySuperOverNumberDesc(matchId).map(superOver -> superOver.getSuperOverNumber() + 1).orElse(1);
    }
}