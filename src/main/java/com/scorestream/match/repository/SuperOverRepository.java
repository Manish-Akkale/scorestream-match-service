package com.scorestream.match.repository;

import com.scorestream.match.entity.SuperOver;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SuperOverRepository extends BaseRepository<SuperOver, Long> {

    Optional<SuperOver> findByMatch_IdAndSuperOverNumber(Long matchId, Integer superOverNumber);

    boolean existsByMatch_IdAndSuperOverNumber(Long matchId, Integer superOverNumber);

    List<SuperOver> findByMatch_IdOrderBySuperOverNumberAsc(Long matchId);

    List<SuperOver> findByMatch_IdAndActiveTrueOrderBySuperOverNumberAsc(Long matchId);

    List<SuperOver> findByMatch_IdAndCompletedTrueOrderBySuperOverNumberAsc(Long matchId);

    Optional<SuperOver> findFirstByMatch_IdAndActiveTrueOrderBySuperOverNumberDesc(Long matchId);

    List<SuperOver> findByWinnerTeamId(Long winnerTeamId);
}