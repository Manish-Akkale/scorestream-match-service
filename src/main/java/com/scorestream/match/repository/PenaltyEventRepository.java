package com.scorestream.match.repository;

import com.scorestream.match.entity.PenaltyEvent;
import com.scorestream.match.enums.PenaltyType;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PenaltyEventRepository extends BaseRepository<PenaltyEvent, Long> {

    List<PenaltyEvent> findByMatch_IdOrderByBallSequenceDesc(Long matchId);

    List<PenaltyEvent> findByInnings_IdOrderByBallSequenceDesc(Long inningsId);

    List<PenaltyEvent> findByMatch_IdAndTeamIdOrderByBallSequenceDesc(Long matchId, Long teamId);

    List<PenaltyEvent> findByMatch_IdAndTypeOrderByBallSequenceDesc(Long matchId, PenaltyType type);

    List<PenaltyEvent> findByMatch_IdAndActiveTrueOrderByBallSequenceDesc(Long matchId);
}