package com.scorestream.match.service.impl;

import com.scorestream.match.entity.BallEvent;
import com.scorestream.match.entity.Innings;
import com.scorestream.match.entity.MatchPlayer;
import com.scorestream.match.entity.Partnership;
import com.scorestream.match.exception.ExceptionFactory;
import com.scorestream.match.repository.PartnershipRepository;
import com.scorestream.match.service.PartnershipUpdaterService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PartnershipUpdaterServiceImpl implements PartnershipUpdaterService {

    private final PartnershipRepository partnershipRepository;

    @Override
    @Transactional
    public void initializePartnership(Innings innings, BallEvent ballEvent) {
        validateRequiredData(innings, ballEvent);

        if (hasActivePartnership(innings.getId())) {
            return;
        }

        Partnership partnership = Partnership.builder().match(innings.getMatch()).innings(innings).teamId(innings.getBattingTeamId()).teamName(innings.getBattingTeamName()).batsmanOne(ballEvent.getStriker()).batsmanOneName(ballEvent.getStriker().getPlayerName()).batsmanTwo(ballEvent.getNonStriker()).batsmanTwoName(ballEvent.getNonStriker().getPlayerName()).wicketNumber(innings.getWickets()).startBallSequence(ballEvent.getBallSequence()).runs(0).balls(0).batsmanOneRuns(0).batsmanOneBalls(0).batsmanTwoRuns(0).batsmanTwoBalls(0).build();

        partnershipRepository.save(partnership);
    }

    @Override
    @Transactional
    public void updatePartnershipForBall(Innings innings, BallEvent ballEvent) {
        validateRequiredData(innings, ballEvent);

        Partnership partnership = getOrCreateActivePartnership(innings, ballEvent);

        if (ballEvent.getTotalRuns() > 0) {
            applyRunsToPartnership(partnership, ballEvent);
        } else if (ballEvent.isLegalDelivery()) {
            applyDotBallToPartnership(partnership, ballEvent);
        }

        if (ballEvent.isWicket()) {
            partnership.closePartnership(ballEvent.getBallSequence());
        }

        partnershipRepository.save(partnership);
    }

    /*
     * =========================================
     * PARTNERSHIP HELPERS
     * =========================================
     */

    private Partnership getOrCreateActivePartnership(Innings innings, BallEvent ballEvent) {
        return partnershipRepository.findFirstByInnings_IdAndActiveTrueOrderByWicketNumberDesc(innings.getId()).orElseGet(() -> createPartnership(innings, ballEvent));
    }

    private Partnership createPartnership(Innings innings, BallEvent ballEvent) {
        Partnership partnership = Partnership.builder().match(innings.getMatch()).innings(innings).teamId(innings.getBattingTeamId()).teamName(innings.getBattingTeamName()).batsmanOne(ballEvent.getStriker()).batsmanOneName(ballEvent.getStriker().getPlayerName()).batsmanTwo(ballEvent.getNonStriker()).batsmanTwoName(ballEvent.getNonStriker().getPlayerName()).wicketNumber(innings.getWickets()).startBallSequence(ballEvent.getBallSequence()).runs(0).balls(0).batsmanOneRuns(0).batsmanOneBalls(0).batsmanTwoRuns(0).batsmanTwoBalls(0).build();

        return partnershipRepository.save(partnership);
    }

    private boolean hasActivePartnership(Long inningsId) {
        return partnershipRepository.findFirstByInnings_IdAndActiveTrueOrderByWicketNumberDesc(inningsId).isPresent();
    }

    /*
     * =========================================
     * RUN APPLY LOGIC
     * =========================================
     */

    private void applyRunsToPartnership(Partnership partnership, BallEvent ballEvent) {
        Integer batsmanRuns = ballEvent.getBatsmanRuns();
        Integer extraRuns = ballEvent.getExtraRuns();

        if (batsmanRuns != null && batsmanRuns > 0) {
            applyBatsmanRuns(partnership, ballEvent.getStriker(), batsmanRuns, ballEvent.isLegalDelivery());
        }

        if (extraRuns != null && extraRuns > 0) {
            partnership.addExtras(extraRuns, ballEvent.isLegalDelivery());
        }
    }

    private void applyDotBallToPartnership(Partnership partnership, BallEvent ballEvent) {
        applyBatsmanRuns(partnership, ballEvent.getStriker(), 0, true);
    }

    private void applyBatsmanRuns(Partnership partnership, MatchPlayer striker, Integer runs, boolean legalBall) {
        if (partnership.getBatsmanOne().getId().equals(striker.getId())) {
            partnership.addRunsForBatsmanOne(runs, legalBall);
            return;
        }

        if (partnership.getBatsmanTwo().getId().equals(striker.getId())) {
            partnership.addRunsForBatsmanTwo(runs, legalBall);
            return;
        }

        throw ExceptionFactory.playerDoesNotBelongToMatch();
    }

    /*
     * =========================================
     * VALIDATION
     * =========================================
     */

    private void validateRequiredData(Innings innings, BallEvent ballEvent) {
        if (innings == null) {
            throw ExceptionFactory.inningsNotFound();
        }

        if (ballEvent == null) {
            throw ExceptionFactory.ballEventNotFound();
        }

        if (ballEvent.getStriker() == null || ballEvent.getNonStriker() == null) {
            throw ExceptionFactory.playerDoesNotBelongToMatch();
        }

        if (!ballEvent.getStriker().getTeamId().equals(innings.getBattingTeamId()) || !ballEvent.getNonStriker().getTeamId().equals(innings.getBattingTeamId())) {
            throw ExceptionFactory.playerDoesNotBelongToMatch();
        }
    }
}