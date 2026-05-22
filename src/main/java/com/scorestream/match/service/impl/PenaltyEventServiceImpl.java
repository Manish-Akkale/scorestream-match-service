package com.scorestream.match.service.impl;

import com.scorestream.match.client.response.TeamClientResponse;
import com.scorestream.match.constant.message.ValidationMessages;
import com.scorestream.match.dto.request.CreatePenaltyEventRequest;
import com.scorestream.match.dto.response.PenaltyEventResponse;
import com.scorestream.match.entity.BallEvent;
import com.scorestream.match.entity.Innings;
import com.scorestream.match.entity.Match;
import com.scorestream.match.entity.PenaltyEvent;
import com.scorestream.match.enums.PenaltyType;
import com.scorestream.match.exception.BadRequestException;
import com.scorestream.match.exception.ExceptionFactory;
import com.scorestream.match.external.TeamLookupService;
import com.scorestream.match.mapper.PenaltyEventMapper;
import com.scorestream.match.repository.BallEventRepository;
import com.scorestream.match.repository.InningsRepository;
import com.scorestream.match.repository.MatchRepository;
import com.scorestream.match.repository.PenaltyEventRepository;
import com.scorestream.match.service.PenaltyEventService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PenaltyEventServiceImpl implements PenaltyEventService {

    private final MatchRepository matchRepository;
    private final InningsRepository inningsRepository;
    private final BallEventRepository ballEventRepository;
    private final PenaltyEventRepository penaltyEventRepository;

    private final PenaltyEventMapper penaltyEventMapper;
    private final TeamLookupService teamLookupService;

    @Override
    @Transactional
    public PenaltyEventResponse createPenaltyEvent(Long matchId, CreatePenaltyEventRequest request) {
        Match match = findMatchById(matchId);

        TeamClientResponse team = teamLookupService.getActiveTeam(request.teamId());
        validateTeamBelongsToMatch(match, team.id());

        Innings innings = resolveInnings(request.inningsId(), matchId);

        BallEvent ballEvent = resolveBallEvent(request.ballEventId(), matchId);

        validateBallBelongsToInningsIfBothPresent(ballEvent, innings);

        PenaltyType penaltyType = parsePenaltyType(request.type());

        PenaltyEvent penaltyEvent = PenaltyEvent.builder().match(match).innings(innings).ballEvent(ballEvent).teamId(team.id()).teamName(team.name()).type(penaltyType).runs(request.runs()).reason(request.reason()).build();

        PenaltyEvent savedPenaltyEvent = penaltyEventRepository.save(penaltyEvent);

        return penaltyEventMapper.toResponse(savedPenaltyEvent);
    }

    @Override
    public List<PenaltyEventResponse> getMatchPenalties(Long matchId) {
        validateMatchExists(matchId);

        return penaltyEventRepository.findByMatch_IdAndActiveTrueOrderByBallSequenceDesc(matchId).stream().map(penaltyEventMapper::toResponse).toList();
    }

    @Override
    public List<PenaltyEventResponse> getInningsPenalties(Long inningsId) {
        validateInningsExists(inningsId);

        return penaltyEventRepository.findByInnings_IdOrderByBallSequenceDesc(inningsId).stream().map(penaltyEventMapper::toResponse).toList();
    }

    @Override
    public List<PenaltyEventResponse> getTeamPenalties(Long matchId, Long teamId) {
        validateMatchExists(matchId);

        return penaltyEventRepository.findByMatch_IdAndTeamIdOrderByBallSequenceDesc(matchId, teamId).stream().map(penaltyEventMapper::toResponse).toList();
    }

    @Override
    @Transactional
    public void deactivatePenaltyEvent(Long penaltyEventId) {
        PenaltyEvent penaltyEvent = penaltyEventRepository.findById(penaltyEventId).orElseThrow(ExceptionFactory::penaltyEventNotFound);

        penaltyEvent.deactivate();

        penaltyEventRepository.save(penaltyEvent);
    }

    private Match findMatchById(Long matchId) {
        return matchRepository.findById(matchId).orElseThrow(ExceptionFactory::matchNotFound);
    }

    private Innings resolveInnings(Long inningsId, Long matchId) {
        if (inningsId == null) {
            return null;
        }

        Innings innings = inningsRepository.findById(inningsId).orElseThrow(ExceptionFactory::inningsNotFound);

        if (!innings.getMatch().getId().equals(matchId)) {
            throw new BadRequestException(ValidationMessages.INNINGS_DOES_NOT_BELONG_TO_MATCH);
        }

        return innings;
    }

    private BallEvent resolveBallEvent(Long ballEventId, Long matchId) {
        if (ballEventId == null) {
            return null;
        }

        BallEvent ballEvent = ballEventRepository.findById(ballEventId).orElseThrow(ExceptionFactory::ballEventNotFound);

        if (!ballEvent.getMatch().getId().equals(matchId)) {
            throw new BadRequestException(ValidationMessages.BALL_EVENT_DOES_NOT_BELONG_TO_MATCH);
        }

        return ballEvent;
    }

    private void validateBallBelongsToInningsIfBothPresent(BallEvent ballEvent, Innings innings) {
        if (ballEvent == null || innings == null) {
            return;
        }

        if (!ballEvent.getInnings().getId().equals(innings.getId())) {
            throw new BadRequestException(ValidationMessages.BALL_EVENT_DOES_NOT_BELONG_TO_INNINGS);
        }
    }

    private void validateTeamBelongsToMatch(Match match, Long teamId) {
        if (!match.involvesTeam(teamId)) {
            throw ExceptionFactory.teamDoesNotBelongToMatch();
        }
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

    private PenaltyType parsePenaltyType(String type) {
        if (type == null || type.isBlank()) {
            throw new BadRequestException(ValidationMessages.PENALTY_TYPE_REQUIRED);
        }

        try {
            return PenaltyType.valueOf(type.trim().toUpperCase());
        } catch (Exception exception) {
            throw new BadRequestException(ValidationMessages.INVALID_PENALTY_TYPE);
        }
    }
}