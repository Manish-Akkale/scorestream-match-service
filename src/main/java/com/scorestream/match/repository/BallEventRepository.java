package com.scorestream.match.repository;

import com.scorestream.match.entity.BallEvent;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BallEventRepository extends BaseRepository<BallEvent, Long> {

    Optional<BallEvent> findTopByInnings_IdOrderByBallSequenceDesc(Long inningsId);

    List<BallEvent> findByInnings_IdOrderByBallSequence(Long inningsId);

    List<BallEvent> findByMatch_IdOrderByBallSequence(Long matchId);

    List<BallEvent> findByMatch_IdAndInnings_IdOrderByBallSequence(Long matchId, Long inningsId);

    boolean existsByInnings_IdAndBallSequence(Long inningsId, Integer ballSequence);
}