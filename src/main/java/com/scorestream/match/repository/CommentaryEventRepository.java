package com.scorestream.match.repository;

import com.scorestream.match.entity.CommentaryEvent;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CommentaryEventRepository extends BaseRepository<CommentaryEvent, Long> {

    List<CommentaryEvent> findByMatch_IdOrderByBallSequenceDesc(Long matchId);

    List<CommentaryEvent> findByInnings_IdOrderByBallSequenceDesc(Long inningsId);

    Optional<CommentaryEvent> findByBallEvent_Id(Long ballEventId);

    List<CommentaryEvent> findByMatch_IdAndPinnedTrueOrderByBallSequenceDesc(Long matchId);

    List<CommentaryEvent> findByMatch_IdAndActiveTrueOrderByBallSequenceDesc(Long matchId);
}