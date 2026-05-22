package com.scorestream.match.repository;

import com.scorestream.match.entity.ReviewEvent;
import com.scorestream.match.enums.ReviewDecision;
import com.scorestream.match.enums.ReviewType;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewEventRepository
        extends BaseRepository<ReviewEvent, Long> {

    List<ReviewEvent> findByMatch_IdOrderByBallSequenceDesc(
            Long matchId
    );

    List<ReviewEvent> findByInnings_IdOrderByBallSequenceDesc(
            Long inningsId
    );

    List<ReviewEvent> findByMatch_IdAndTeamIdOrderByBallSequenceDesc(
            Long matchId,
            Long teamId
    );

    List<ReviewEvent> findByMatch_IdAndPlayerIdOrderByBallSequenceDesc(
            Long matchId,
            Long playerId
    );

    List<ReviewEvent> findByMatch_IdAndTypeOrderByBallSequenceDesc(
            Long matchId,
            ReviewType type
    );

    List<ReviewEvent> findByMatch_IdAndDecisionOrderByBallSequenceDesc(
            Long matchId,
            ReviewDecision decision
    );

    List<ReviewEvent> findByMatch_IdAndActiveTrueOrderByBallSequenceDesc(
            Long matchId
    );
}