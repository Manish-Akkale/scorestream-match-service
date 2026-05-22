package com.scorestream.match.service.impl;

import com.scorestream.match.entity.BallEvent;
import com.scorestream.match.entity.Innings;
import com.scorestream.match.entity.MatchPlayer;
import com.scorestream.match.entity.PlayerBattingScorecard;
import com.scorestream.match.entity.PlayerBowlingScorecard;
import com.scorestream.match.entity.PlayerFieldingScorecard;
import com.scorestream.match.enums.BallType;
import com.scorestream.match.enums.WicketType;
import com.scorestream.match.exception.ExceptionFactory;
import com.scorestream.match.repository.PlayerBattingScorecardRepository;
import com.scorestream.match.repository.PlayerBowlingScorecardRepository;
import com.scorestream.match.repository.PlayerFieldingScorecardRepository;
import com.scorestream.match.service.ScorecardUpdaterService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ScorecardUpdaterServiceImpl implements ScorecardUpdaterService {

    private final PlayerBattingScorecardRepository battingScorecardRepository;
    private final PlayerBowlingScorecardRepository bowlingScorecardRepository;
    private final PlayerFieldingScorecardRepository fieldingScorecardRepository;

    @Override
    @Transactional
    public void initializePlayerScorecards(
            Innings innings,
            MatchPlayer batterOne,
            MatchPlayer batterTwo,
            MatchPlayer bowler
    ) {
        createBattingScorecardIfNotExists(
                innings,
                batterOne
        );

        createBattingScorecardIfNotExists(
                innings,
                batterTwo
        );

        createBowlingScorecardIfNotExists(
                innings,
                bowler
        );

        createFieldingScorecardIfNotExists(
                innings,
                bowler
        );
    }

    @Override
    @Transactional
    public void updateScorecardsForBall(
            Innings innings,
            BallEvent ballEvent
    ) {
        PlayerBattingScorecard strikerBatting =
                getOrCreateBattingScorecard(
                        innings,
                        ballEvent.getStriker()
                );

        PlayerBowlingScorecard bowlerBowling =
                getOrCreateBowlingScorecard(
                        innings,
                        ballEvent.getBowler()
                );

        strikerBatting.addRuns(
                ballEvent.getBatsmanRuns(),
                ballEvent.isLegalDelivery()
        );

        updateBowlingScorecard(
                bowlerBowling,
                ballEvent
        );

        updateFieldingScorecardIfNeeded(
                innings,
                ballEvent
        );

        battingScorecardRepository.save(strikerBatting);
        bowlingScorecardRepository.save(bowlerBowling);
    }

    /*
     * =========================================
     * BATTING
     * =========================================
     */

    private PlayerBattingScorecard getOrCreateBattingScorecard(
            Innings innings,
            MatchPlayer batter
    ) {
        return battingScorecardRepository
                .findByInnings_IdAndBatter_Id(
                        innings.getId(),
                        batter.getId()
                )
                .orElseGet(() -> createBattingScorecard(
                        innings,
                        batter
                ));
    }

    private void createBattingScorecardIfNotExists(
            Innings innings,
            MatchPlayer batter
    ) {
        if (!battingScorecardRepository.existsByInnings_IdAndBatter_Id(
                innings.getId(),
                batter.getId()
        )) {
            battingScorecardRepository.save(
                    createBattingScorecard(
                            innings,
                            batter
                    )
            );
        }
    }

    private PlayerBattingScorecard createBattingScorecard(
            Innings innings,
            MatchPlayer batter
    ) {
        return PlayerBattingScorecard.builder()
                .match(innings.getMatch())
                .innings(innings)
                .teamId(batter.getTeamId())
                .teamName(batter.getTeamName())
                .batter(batter)
                .batterName(batter.getPlayerName())
                .runs(0)
                .balls(0)
                .fours(0)
                .sixes(0)
                .dotBalls(0)
                .build();
    }

    /*
     * =========================================
     * BOWLING
     * =========================================
     */

    private PlayerBowlingScorecard getOrCreateBowlingScorecard(
            Innings innings,
            MatchPlayer bowler
    ) {
        return bowlingScorecardRepository
                .findByInnings_IdAndBowler_Id(
                        innings.getId(),
                        bowler.getId()
                )
                .orElseGet(() -> createBowlingScorecard(
                        innings,
                        bowler
                ));
    }

    private void createBowlingScorecardIfNotExists(
            Innings innings,
            MatchPlayer bowler
    ) {
        if (!bowlingScorecardRepository.existsByInnings_IdAndBowler_Id(
                innings.getId(),
                bowler.getId()
        )) {
            bowlingScorecardRepository.save(
                    createBowlingScorecard(
                            innings,
                            bowler
                    )
            );
        }
    }

    private PlayerBowlingScorecard createBowlingScorecard(
            Innings innings,
            MatchPlayer bowler
    ) {
        return PlayerBowlingScorecard.builder()
                .match(innings.getMatch())
                .innings(innings)
                .teamId(bowler.getTeamId())
                .teamName(bowler.getTeamName())
                .bowler(bowler)
                .bowlerName(bowler.getPlayerName())
                .balls(0)
                .maidens(0)
                .runsConceded(0)
                .wickets(0)
                .dotBalls(0)
                .wides(0)
                .noBalls(0)
                .build();
    }

    private void updateBowlingScorecard(
            PlayerBowlingScorecard bowlingScorecard,
            BallEvent ballEvent
    ) {
        if (ballEvent.getBallType() == BallType.WIDE) {
            bowlingScorecard.addWide(
                    ballEvent.getExtraRuns()
            );
            return;
        }

        if (ballEvent.getBallType() == BallType.NO_BALL) {
            bowlingScorecard.addNoBall(
                    ballEvent.getExtraRuns()
            );
            return;
        }

        if (ballEvent.isLegalDelivery()) {
            bowlingScorecard.addLegalDelivery(
                    ballEvent.getBatsmanRuns(),
                    isBowlerWicket(ballEvent)
            );
        }
    }

    private boolean isBowlerWicket(BallEvent ballEvent) {
        if (!ballEvent.isWicket()) {
            return false;
        }

        return ballEvent.getWicketType() == WicketType.BOWLED
                || ballEvent.getWicketType() == WicketType.CAUGHT
                || ballEvent.getWicketType() == WicketType.CAUGHT_AND_BOWLED
                || ballEvent.getWicketType() == WicketType.LBW
                || ballEvent.getWicketType() == WicketType.STUMPED
                || ballEvent.getWicketType() == WicketType.HIT_WICKET;
    }

    /*
     * =========================================
     * FIELDING
     * =========================================
     */

    private void createFieldingScorecardIfNotExists(
            Innings innings,
            MatchPlayer fielder
    ) {
        if (!fieldingScorecardRepository.existsByInnings_IdAndFielder_Id(
                innings.getId(),
                fielder.getId()
        )) {
            fieldingScorecardRepository.save(
                    createFieldingScorecard(
                            innings,
                            fielder
                    )
            );
        }
    }

    private PlayerFieldingScorecard getOrCreateFieldingScorecard(
            Innings innings,
            MatchPlayer fielder
    ) {
        return fieldingScorecardRepository
                .findByInnings_IdAndFielder_Id(
                        innings.getId(),
                        fielder.getId()
                )
                .orElseGet(() -> createFieldingScorecard(
                        innings,
                        fielder
                ));
    }

    private PlayerFieldingScorecard createFieldingScorecard(
            Innings innings,
            MatchPlayer fielder
    ) {
        return PlayerFieldingScorecard.builder()
                .match(innings.getMatch())
                .innings(innings)
                .teamId(fielder.getTeamId())
                .teamName(fielder.getTeamName())
                .fielder(fielder)
                .fielderName(fielder.getPlayerName())
                .catches(0)
                .runOuts(0)
                .stumpings(0)
                .directHits(0)
                .assistedRunOuts(0)
                .build();
    }

    private void updateFieldingScorecardIfNeeded(
            Innings innings,
            BallEvent ballEvent
    ) {
        if (!ballEvent.isWicket() || ballEvent.getFielder() == null) {
            return;
        }

        PlayerFieldingScorecard fieldingScorecard =
                getOrCreateFieldingScorecard(
                        innings,
                        ballEvent.getFielder()
                );

        if (ballEvent.getWicketType() == WicketType.CAUGHT
                || ballEvent.getWicketType() == WicketType.CAUGHT_AND_BOWLED) {
            fieldingScorecard.addCatch();
        }

        if (ballEvent.getWicketType() == WicketType.RUN_OUT) {
            fieldingScorecard.addRunOut();
        }

        if (ballEvent.getWicketType() == WicketType.STUMPED) {
            fieldingScorecard.addStumping();
        }

        fieldingScorecardRepository.save(fieldingScorecard);
    }
}