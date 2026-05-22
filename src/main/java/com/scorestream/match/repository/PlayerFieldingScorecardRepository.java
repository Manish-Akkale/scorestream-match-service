package com.scorestream.match.repository;

import com.scorestream.match.entity.PlayerFieldingScorecard;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PlayerFieldingScorecardRepository extends BaseRepository<PlayerFieldingScorecard, Long> {

    Optional<PlayerFieldingScorecard> findByInnings_IdAndFielder_Id(Long inningsId, Long fielderId);

    boolean existsByInnings_IdAndFielder_Id(Long inningsId, Long fielderId);

    List<PlayerFieldingScorecard> findByMatch_Id(Long matchId);

    List<PlayerFieldingScorecard> findByInnings_Id(Long inningsId);

    List<PlayerFieldingScorecard> findByInnings_IdAndTeamId(Long inningsId, Long teamId);

    List<PlayerFieldingScorecard> findByMatch_IdAndTeamId(Long matchId, Long teamId);

    List<PlayerFieldingScorecard> findByInnings_IdOrderByFielderNameAsc(Long inningsId);

    List<PlayerFieldingScorecard> findByMatch_IdOrderByFielderNameAsc(Long matchId);
}