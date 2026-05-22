package com.scorestream.match.service.impl;

import com.scorestream.match.entity.BallEvent;
import com.scorestream.match.entity.Innings;
import com.scorestream.match.entity.Powerplay;
import com.scorestream.match.repository.PowerplayRepository;
import com.scorestream.match.service.PowerplayUpdaterService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PowerplayUpdaterServiceImpl implements PowerplayUpdaterService {

    private final PowerplayRepository powerplayRepository;

    @Override
    @Transactional
    public void updatePowerplayForBall(
            Innings innings,
            BallEvent ballEvent
    ) {
        if (innings == null || ballEvent == null) {
            return;
        }

        if (!ballEvent.isLegalDelivery()) {
            return;
        }

        List<Powerplay> activePowerplays =
                powerplayRepository.findByInnings_IdAndActiveTrueOrderByStartOverAsc(
                        innings.getId()
                );

        for (Powerplay powerplay : activePowerplays) {
            if (powerplay.isOverWithinPowerplay(ballEvent.getOverNumber())) {
                powerplay.addRuns(ballEvent.getTotalRuns());

                if (ballEvent.isWicket()) {
                    powerplay.addWicket();
                }

                powerplayRepository.save(powerplay);
            }
        }
    }
}