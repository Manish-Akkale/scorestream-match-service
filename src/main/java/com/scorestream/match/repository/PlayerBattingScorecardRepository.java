package com.scorestream.match.repository;

import com.scorestream.match.entity.PlayerBattingScorecard;

import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PlayerBattingScorecardRepository extends BaseRepository<PlayerBattingScorecard, Long> {

    Optional<PlayerBattingScorecard> findByInnings_IdAndBatter_Id(Long inningsId, Long batterId);

    boolean existsByInnings_IdAndBatter_Id(Long inningsId, Long batterId);

    List<PlayerBattingScorecard> findByMatch_Id(Long matchId);

    List<PlayerBattingScorecard> findByInnings_IdOrderByBatterNameAsc(Long inningsId);
}