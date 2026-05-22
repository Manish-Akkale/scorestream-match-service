package com.scorestream.match.repository;

import com.scorestream.match.entity.MatchState;
import com.scorestream.match.enums.MatchPhase;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MatchStateRepository extends BaseRepository<MatchState, Long> {

    Optional<MatchState> findByMatch_Id(Long matchId);

    boolean existsByMatch_Id(Long matchId);

    List<MatchState> findByPhase(MatchPhase phase);

    List<MatchState> findByBattingTeamId(Long battingTeamId);

    List<MatchState> findByBowlingTeamId(Long bowlingTeamId);
}