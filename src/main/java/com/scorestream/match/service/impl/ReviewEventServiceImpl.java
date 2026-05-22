package com.scorestream.match.service.impl;

import com.scorestream.match.client.response.TeamClientResponse;
import com.scorestream.match.constant.message.ValidationMessages;
import com.scorestream.match.dto.request.CreateReviewEventRequest;
import com.scorestream.match.dto.response.ReviewEventResponse;
import com.scorestream.match.entity.BallEvent;
import com.scorestream.match.entity.Innings;
import com.scorestream.match.entity.Match;
import com.scorestream.match.entity.ReviewEvent;
import com.scorestream.match.enums.ReviewDecision;
import com.scorestream.match.enums.ReviewType;
import com.scorestream.match.exception.BadRequestException;
import com.scorestream.match.exception.ExceptionFactory;
import com.scorestream.match.external.TeamLookupService;
import com.scorestream.match.mapper.ReviewEventMapper;
import com.scorestream.match.repository.BallEventRepository;
import com.scorestream.match.repository.InningsRepository;
import com.scorestream.match.repository.MatchRepository;
import com.scorestream.match.repository.ReviewEventRepository;
import com.scorestream.match.service.ReviewEventService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ReviewEventServiceImpl implements ReviewEventService {

    private final MatchRepository matchRepository;
    private final InningsRepository inningsRepository;
    private final BallEventRepository ballEventRepository;
    private final ReviewEventRepository reviewEventRepository;

    private final ReviewEventMapper reviewEventMapper;
    private final TeamLookupService teamLookupService;

    @Override
    @Transactional
    public ReviewEventResponse createReviewEvent(
            Long matchId,
            CreateReviewEventRequest request
    ) {
        Match match = findMatchById(matchId);

        TeamClientResponse team = teamLookupService.getActiveTeam(request.teamId());
        validateTeamBelongsToMatch(match, team.id());

        Innings innings = resolveInnings(request.inningsId(), matchId);
        BallEvent ballEvent = resolveBallEvent(request.ballEventId(), matchId);

        validateBallBelongsToInningsIfBothPresent(ballEvent, innings);

        ReviewType type = parseReviewType(request.type());
        ReviewDecision decision = parseReviewDecision(request.decision());

        ReviewEvent reviewEvent = ReviewEvent.builder()
                .match(match)
                .innings(innings)
                .ballEvent(ballEvent)
                .teamId(team.id())
                .teamName(team.name())
                .playerId(request.playerId())
                .type(type)
                .decision(decision)
                .reason(request.reason())
                .build();

        ReviewEvent savedReviewEvent =
                reviewEventRepository.save(reviewEvent);

        return reviewEventMapper.toResponse(savedReviewEvent);
    }

    @Override
    public List<ReviewEventResponse> getMatchReviews(Long matchId) {
        validateMatchExists(matchId);

        return reviewEventRepository
                .findByMatch_IdAndActiveTrueOrderByBallSequenceDesc(matchId)
                .stream()
                .map(reviewEventMapper::toResponse)
                .toList();
    }

    @Override
    public List<ReviewEventResponse> getInningsReviews(Long inningsId) {
        validateInningsExists(inningsId);

        return reviewEventRepository
                .findByInnings_IdOrderByBallSequenceDesc(inningsId)
                .stream()
                .map(reviewEventMapper::toResponse)
                .toList();
    }

    @Override
    public List<ReviewEventResponse> getTeamReviews(
            Long matchId,
            Long teamId
    ) {
        validateMatchExists(matchId);

        return reviewEventRepository
                .findByMatch_IdAndTeamIdOrderByBallSequenceDesc(matchId, teamId)
                .stream()
                .map(reviewEventMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public void deactivateReviewEvent(Long reviewEventId) {
        ReviewEvent reviewEvent = reviewEventRepository.findById(reviewEventId)
                .orElseThrow(ExceptionFactory::reviewEventNotFound);

        reviewEvent.deactivate();

        reviewEventRepository.save(reviewEvent);
    }

    private Match findMatchById(Long matchId) {
        return matchRepository.findById(matchId)
                .orElseThrow(ExceptionFactory::matchNotFound);
    }

    private Innings resolveInnings(
            Long inningsId,
            Long matchId
    ) {
        if (inningsId == null) {
            return null;
        }

        Innings innings = inningsRepository.findById(inningsId)
                .orElseThrow(ExceptionFactory::inningsNotFound);

        if (!innings.getMatch().getId().equals(matchId)) {
            throw new BadRequestException(
                    ValidationMessages.INNINGS_DOES_NOT_BELONG_TO_MATCH
            );
        }

        return innings;
    }

    private BallEvent resolveBallEvent(
            Long ballEventId,
            Long matchId
    ) {
        if (ballEventId == null) {
            return null;
        }

        BallEvent ballEvent = ballEventRepository.findById(ballEventId)
                .orElseThrow(ExceptionFactory::ballEventNotFound);

        if (!ballEvent.getMatch().getId().equals(matchId)) {
            throw new BadRequestException(
                    ValidationMessages.BALL_EVENT_DOES_NOT_BELONG_TO_MATCH
            );
        }

        return ballEvent;
    }

    private void validateBallBelongsToInningsIfBothPresent(
            BallEvent ballEvent,
            Innings innings
    ) {
        if (ballEvent == null || innings == null) {
            return;
        }

        if (!ballEvent.getInnings().getId().equals(innings.getId())) {
            throw new BadRequestException(
                    ValidationMessages.BALL_EVENT_DOES_NOT_BELONG_TO_INNINGS
            );
        }
    }

    private void validateTeamBelongsToMatch(
            Match match,
            Long teamId
    ) {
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

    private ReviewType parseReviewType(String type) {
        try {
            return ReviewType.valueOf(type.trim().toUpperCase());
        } catch (Exception exception) {
            throw new BadRequestException(
                    ValidationMessages.INVALID_REVIEW_TYPE
            );
        }
    }

    private ReviewDecision parseReviewDecision(String decision) {
        try {
            return ReviewDecision.valueOf(decision.trim().toUpperCase());
        } catch (Exception exception) {
            throw new BadRequestException(
                    ValidationMessages.INVALID_REVIEW_DECISION
            );
        }
    }
}