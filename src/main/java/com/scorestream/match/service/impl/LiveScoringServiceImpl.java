package com.scorestream.match.service.impl;

import com.scorestream.match.constant.message.ValidationMessages;
import com.scorestream.match.dto.request.RecordBallRequest;
import com.scorestream.match.dto.request.SyncPlayersRequest;
import com.scorestream.match.entity.BallEvent;
import com.scorestream.match.entity.Innings;
import com.scorestream.match.entity.Match;
import com.scorestream.match.entity.MatchPlayer;
import com.scorestream.match.entity.MatchState;
import com.scorestream.match.enums.BallType;
import com.scorestream.match.enums.ExtraType;
import com.scorestream.match.enums.InningsStatus;
import com.scorestream.match.enums.WicketType;
import com.scorestream.match.exception.BadRequestException;
import com.scorestream.match.exception.ExceptionFactory;
import com.scorestream.match.repository.BallEventRepository;
import com.scorestream.match.repository.InningsRepository;
import com.scorestream.match.repository.MatchPlayerRepository;
import com.scorestream.match.repository.MatchRepository;
import com.scorestream.match.repository.MatchStateRepository;
import com.scorestream.match.service.LiveScoringService;
import com.scorestream.match.service.PartnershipUpdaterService;
import com.scorestream.match.service.PowerplayUpdaterService;
import com.scorestream.match.service.ScorecardUpdaterService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class LiveScoringServiceImpl implements LiveScoringService {

    private final MatchRepository matchRepository;
    private final MatchStateRepository matchStateRepository;
    private final InningsRepository inningsRepository;
    private final MatchPlayerRepository matchPlayerRepository;
    private final BallEventRepository ballEventRepository;
    private final ScorecardUpdaterService scorecardUpdaterService;
    private final PartnershipUpdaterService partnershipUpdaterService;
    private final PowerplayUpdaterService powerplayUpdaterService;

    @Override
    @Transactional
    public void syncPlayers(Long matchId, SyncPlayersRequest request) {
        MatchState matchState = findMatchStateByMatchId(matchId);

        MatchPlayer striker = findMatchPlayer(request.strikerId(), matchId);

        MatchPlayer nonStriker = findMatchPlayer(request.nonStrikerId(), matchId);

        MatchPlayer bowler = findMatchPlayer(request.bowlerId(), matchId);

        validateSyncPlayers(matchState, striker, nonStriker, bowler);

        matchState.changeStriker(striker);
        matchState.changeNonStriker(nonStriker);
        matchState.changeBowler(bowler);

        matchStateRepository.save(matchState);
    }

    @Override
    @Transactional
    public void recordBall(Long matchId, RecordBallRequest request) {
        Match match = findMatchById(matchId);
        MatchState matchState = findMatchStateByMatchId(matchId);
        Innings innings = findActiveInnings(matchId);

        validateMatchAndInningsForScoring(match, matchState, innings);

        MatchPlayer striker = requireCurrentStriker(matchState);
        MatchPlayer nonStriker = requireCurrentNonStriker(matchState);
        MatchPlayer bowler = requireCurrentBowler(matchState);

        BallType ballType = parseBallType(request.ballType());
        ExtraType extraType = parseExtraType(ballType, request.extraType());

        int batsmanRuns = safeInt(request.batsmanRuns());
        int extraRuns = safeInt(request.extraRuns());

        validateRunsForBall(ballType, batsmanRuns, extraRuns);

        boolean wicket = Boolean.TRUE.equals(request.wicket());

        WicketType wicketType = parseWicketType(request.wicketType());

        boolean legalDelivery = isLegalDelivery(ballType, request.legalDelivery());

        MatchPlayer dismissedPlayer = resolveDismissedPlayer(wicket, request.dismissedPlayerId(), matchId, striker, nonStriker);

        MatchPlayer fielder = resolveFielder(request.fielderId(), matchId, innings);

        int nextSequence = nextBallSequence(innings.getId());
        int overNumber = calculateOverNumber(nextSequence);
        int ballNumber = calculateBallNumber(nextSequence);

        BallEvent ballEvent = BallEvent.builder().match(match).innings(innings).striker(striker).nonStriker(nonStriker).bowler(bowler).overNumber(overNumber).ballNumber(ballNumber).ballSequence(nextSequence).ballType(ballType).extraType(extraType).batsmanRuns(batsmanRuns).extraRuns(extraRuns).legalDelivery(legalDelivery).commentary(request.commentary()).build();

        if (Boolean.TRUE.equals(request.freeHit())) {
            ballEvent.markFreeHit();
        }

        if (wicket) {
            if (wicketType == null) {
                throw new BadRequestException(ValidationMessages.INVALID_WICKET_TYPE);
            }

            ballEvent.markAsWicket(wicketType, dismissedPlayer, fielder);
        }

        BallEvent savedBallEvent = ballEventRepository.save(ballEvent);

        scorecardUpdaterService.updateScorecardsForBall(innings, savedBallEvent);

        partnershipUpdaterService.updatePartnershipForBall(innings, savedBallEvent);

        powerplayUpdaterService.updatePowerplayForBall(innings, savedBallEvent);

        applyBallToInnings(innings, savedBallEvent);

        inningsRepository.save(innings);

        applyBallToMatchState(matchState, innings, savedBallEvent);

        matchStateRepository.save(matchState);
    }

    @Override
    @Transactional
    public void undoLastBall(Long matchId) {
        Innings innings = findActiveInnings(matchId);

        BallEvent lastBall = ballEventRepository.findTopByInnings_IdOrderByBallSequenceDesc(innings.getId()).orElseThrow(ExceptionFactory::ballEventNotFound);

        ballEventRepository.delete(lastBall);

        rebuildMatchState(matchId, innings.getId());
    }

    /*
     * =========================================
     * FINDERS
     * =========================================
     */

    private Match findMatchById(Long matchId) {
        return matchRepository.findById(matchId).orElseThrow(ExceptionFactory::matchNotFound);
    }

    private MatchState findMatchStateByMatchId(Long matchId) {
        return matchStateRepository.findByMatch_Id(matchId).orElseThrow(ExceptionFactory::matchStateNotFound);
    }

    private Innings findActiveInnings(Long matchId) {
        return inningsRepository.findFirstByMatch_IdAndStatusOrderByInningsNumberDesc(matchId, InningsStatus.IN_PROGRESS).orElseThrow(ExceptionFactory::inningsNotFound);
    }

    private MatchPlayer findMatchPlayer(Long matchPlayerId, Long matchId) {
        MatchPlayer matchPlayer = matchPlayerRepository.findById(matchPlayerId).orElseThrow(ExceptionFactory::matchPlayerNotFound);

        if (!matchPlayer.getMatch().getId().equals(matchId)) {
            throw ExceptionFactory.playerDoesNotBelongToMatch();
        }

        return matchPlayer;
    }

    /*
     * =========================================
     * REQUIRED CURRENT PLAYERS
     * =========================================
     */

    private MatchPlayer requireCurrentStriker(MatchState matchState) {
        if (matchState.getStriker() == null) {
            throw new BadRequestException(ValidationMessages.STRIKER_REQUIRED);
        }

        return matchState.getStriker();
    }

    private MatchPlayer requireCurrentNonStriker(MatchState matchState) {
        if (matchState.getNonStriker() == null) {
            throw new BadRequestException(ValidationMessages.NON_STRIKER_REQUIRED);
        }

        return matchState.getNonStriker();
    }

    private MatchPlayer requireCurrentBowler(MatchState matchState) {
        if (matchState.getBowler() == null) {
            throw new BadRequestException(ValidationMessages.BOWLER_REQUIRED);
        }

        return matchState.getBowler();
    }

    /*
     * =========================================
     * VALIDATIONS
     * =========================================
     */

    private void validateSyncPlayers(MatchState matchState, MatchPlayer striker, MatchPlayer nonStriker, MatchPlayer bowler) {
        if (striker.getId().equals(nonStriker.getId())) {
            throw new BadRequestException(ValidationMessages.STRIKER_NON_STRIKER_CANNOT_BE_SAME);
        }

        if (matchState.getBattingTeamId() == null || matchState.getBowlingTeamId() == null) {
            throw new BadRequestException(ValidationMessages.INNINGS_NOT_STARTED);
        }

        if (!striker.getTeamId().equals(matchState.getBattingTeamId()) || !nonStriker.getTeamId().equals(matchState.getBattingTeamId())) {
            throw ExceptionFactory.playerDoesNotBelongToMatch();
        }

        if (!bowler.getTeamId().equals(matchState.getBowlingTeamId())) {
            throw ExceptionFactory.playerDoesNotBelongToMatch();
        }

        if (!striker.isPlayingXi() || !nonStriker.isPlayingXi() || !bowler.isPlayingXi()) {
            throw new BadRequestException(ValidationMessages.PLAYER_NOT_IN_PLAYING_XI);
        }

        if (!striker.isActive() || !nonStriker.isActive() || !bowler.isActive()) {
            throw new BadRequestException(ValidationMessages.PLAYER_NOT_ACTIVE);
        }
    }

    private void validateMatchAndInningsForScoring(Match match, MatchState matchState, Innings innings) {
        if (!match.getActive()) {
            throw new BadRequestException(ValidationMessages.MATCH_NOT_ACTIVE);
        }

        if (innings == null || !innings.isInProgress()) {
            throw new BadRequestException(ValidationMessages.ACTIVE_INNINGS_REQUIRED);
        }

        if (matchState == null || !matchState.isInProgress()) {
            throw new BadRequestException(ValidationMessages.INNINGS_NOT_STARTED);
        }
    }

    private void validateRunsForBall(BallType ballType, int batsmanRuns, int extraRuns) {
        if (batsmanRuns < 0 || extraRuns < 0) {
            throw new BadRequestException(ValidationMessages.NEGATIVE_RUNS_NOT_ALLOWED);
        }

        if (ballType == BallType.WIDE && extraRuns <= 0) {
            throw new BadRequestException(ValidationMessages.INVALID_RUNS_FOR_WIDE);
        }

        if (ballType == BallType.NO_BALL && extraRuns <= 0) {
            throw new BadRequestException(ValidationMessages.INVALID_RUNS_FOR_NO_BALL);
        }
    }

    /*
     * =========================================
     * PLAYER RESOLUTION
     * =========================================
     */

    private MatchPlayer resolveDismissedPlayer(boolean wicket, Long dismissedPlayerId, Long matchId, MatchPlayer striker, MatchPlayer nonStriker) {
        if (!wicket) {
            return null;
        }

        if (dismissedPlayerId == null) {
            throw new BadRequestException(ValidationMessages.DISMISSED_PLAYER_REQUIRED);
        }

        MatchPlayer dismissedPlayer = findMatchPlayer(dismissedPlayerId, matchId);

        boolean isCurrentBatter = dismissedPlayer.getId().equals(striker.getId()) || dismissedPlayer.getId().equals(nonStriker.getId());

        if (!isCurrentBatter) {
            throw new BadRequestException(ValidationMessages.DISMISSED_PLAYER_NOT_BATTER);
        }

        return dismissedPlayer;
    }

    private MatchPlayer resolveFielder(Long fielderId, Long matchId, Innings innings) {
        if (fielderId == null) {
            return null;
        }

        MatchPlayer fielder = findMatchPlayer(fielderId, matchId);

        if (!fielder.getTeamId().equals(innings.getBowlingTeamId())) {
            throw new BadRequestException(ValidationMessages.FIELDER_MUST_BE_BOWLING_TEAM_PLAYER);
        }

        return fielder;
    }

    /*
     * =========================================
     * APPLY BALL
     * =========================================
     */

    private void applyBallToInnings(Innings innings, BallEvent savedBallEvent) {
        innings.addRuns(savedBallEvent.getTotalRuns());

        if (savedBallEvent.isLegalDelivery()) {
            innings.addLegalBall();
        }

        if (savedBallEvent.isWicket()) {
            innings.addWicket();
        }

        if (innings.getWickets() >= 10) {
            innings.completeInnings();
        }
    }

    private void applyBallToMatchState(MatchState matchState, Innings innings, BallEvent savedBallEvent) {
        matchState.applyBallEvent(savedBallEvent);

        if (savedBallEvent.isLegalDelivery() && shouldRotateStrike(savedBallEvent)) {
            matchState.rotateStrike();
        }

        if (savedBallEvent.isLegalDelivery() && innings.getBalls() % 6 == 0) {
            matchState.rotateStrike();
        }

        if (innings.isCompleted()) {
            matchState.markInningsBreak();
        }
    }

    /*
     * =========================================
     * UNDO / REBUILD
     * =========================================
     */

    private void rebuildMatchState(Long matchId, Long inningsId) {
        MatchState matchState = findMatchStateByMatchId(matchId);

        Innings innings = inningsRepository.findById(inningsId).orElseThrow(ExceptionFactory::inningsNotFound);

        MatchPlayer striker = matchState.getStriker();
        MatchPlayer nonStriker = matchState.getNonStriker();
        MatchPlayer bowler = matchState.getBowler();

        matchState.startInnings(innings, striker, nonStriker, bowler);

        List<BallEvent> ballEvents = ballEventRepository.findByInnings_IdOrderByBallSequence(inningsId);

        for (BallEvent ballEvent : ballEvents) {
            matchState.applyBallEvent(ballEvent);
        }

        matchStateRepository.save(matchState);
    }

    /*
     * =========================================
     * PARSERS
     * =========================================
     */

    private BallType parseBallType(String value) {
        if (value == null || value.isBlank()) {
            return BallType.NORMAL;
        }

        try {
            return BallType.valueOf(value.trim().toUpperCase());
        } catch (Exception exception) {
            throw new BadRequestException(ValidationMessages.INVALID_BALL_TYPE);
        }
    }

    private ExtraType parseExtraType(BallType ballType, String value) {
        if (ballType == BallType.WIDE) {
            return ExtraType.WIDE;
        }

        if (ballType == BallType.NO_BALL) {
            return ExtraType.NO_BALL;
        }

        if (value == null || value.isBlank()) {
            return ExtraType.NONE;
        }

        try {
            return ExtraType.valueOf(value.trim().toUpperCase());
        } catch (Exception exception) {
            throw new BadRequestException(ValidationMessages.INVALID_EXTRA_TYPE);
        }
    }

    private WicketType parseWicketType(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }

        try {
            return WicketType.valueOf(value.trim().toUpperCase());
        } catch (Exception exception) {
            throw new BadRequestException(ValidationMessages.INVALID_WICKET_TYPE);
        }
    }

    /*
     * =========================================
     * BALL HELPERS
     * =========================================
     */

    private int nextBallSequence(Long inningsId) {
        return ballEventRepository.findTopByInnings_IdOrderByBallSequenceDesc(inningsId).map(ball -> ball.getBallSequence() + 1).orElse(1);
    }

    private int calculateOverNumber(int ballSequence) {
        return (ballSequence - 1) / 6;
    }

    private int calculateBallNumber(int ballSequence) {
        return ((ballSequence - 1) % 6) + 1;
    }

    private boolean shouldRotateStrike(BallEvent ballEvent) {
        return ballEvent.getTotalRuns() % 2 != 0;
    }

    private int safeInt(Integer value) {
        return value == null ? 0 : value;
    }

    private boolean isLegalDelivery(BallType ballType, Boolean legalDelivery) {
        if (ballType == BallType.WIDE || ballType == BallType.NO_BALL || ballType == BallType.DEAD_BALL) {
            return false;
        }

        return legalDelivery == null || legalDelivery;
    }
}