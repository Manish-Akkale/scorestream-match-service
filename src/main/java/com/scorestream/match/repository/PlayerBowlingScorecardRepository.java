package com.scorestream.match.repository;

import com.scorestream.match.entity.PlayerBowlingScorecard;
import com.scorestream.match.enums.BowlingStatus;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PlayerBowlingScorecardRepository extends BaseRepository<PlayerBowlingScorecard, Long> {

    Optional<PlayerBowlingScorecard> findByInnings_IdAndBowler_Id(Long inningsId, Long bowlerId);

    boolean existsByInnings_IdAndBowler_Id(Long inningsId, Long bowlerId);

    List<PlayerBowlingScorecard> findByMatch_Id(Long matchId);

    List<PlayerBowlingScorecard> findByInnings_Id(Long inningsId);

    List<PlayerBowlingScorecard> findByInnings_IdAndTeamId(Long inningsId, Long teamId);

    List<PlayerBowlingScorecard> findByInnings_IdAndStatus(Long inningsId, BowlingStatus status);

    List<PlayerBowlingScorecard> findByInnings_IdOrderByBowlerNameAsc(Long inningsId);
}