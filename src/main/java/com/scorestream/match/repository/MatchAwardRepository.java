package com.scorestream.match.repository;

import com.scorestream.match.entity.MatchAward;
import com.scorestream.match.enums.MatchAwardType;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MatchAwardRepository extends BaseRepository<MatchAward, Long> {

    Optional<MatchAward> findByMatch_IdAndAwardType(Long matchId, MatchAwardType awardType);

    boolean existsByMatch_IdAndAwardType(Long matchId, MatchAwardType awardType);

    List<MatchAward> findByMatch_IdOrderByAwardTypeAsc(Long matchId);

    List<MatchAward> findByMatch_IdAndActiveTrueOrderByAwardTypeAsc(Long matchId);

    List<MatchAward> findByMatchPlayer_Id(Long matchPlayerId);

    List<MatchAward> findByPlayerId(Long playerId);

    List<MatchAward> findByTeamId(Long teamId);
}