package com.scorestream.match.repository;

import com.scorestream.match.entity.MatchPlayer;
import com.scorestream.match.enums.MatchPlayerStatus;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MatchPlayerRepository extends BaseRepository<MatchPlayer, Long> {

    boolean existsByMatch_IdAndPlayerId(Long matchId, Long playerId);

    boolean existsByMatch_IdAndTeamIdAndPlayerId(Long matchId, Long teamId, Long playerId);

    Optional<MatchPlayer> findByMatch_IdAndPlayerId(Long matchId, Long playerId);

    List<MatchPlayer> findByMatch_Id(Long matchId);

    List<MatchPlayer> findByMatch_IdAndTeamId(Long matchId, Long teamId);

    List<MatchPlayer> findByMatch_IdAndTeamIdAndStatus(Long matchId, Long teamId, MatchPlayerStatus status);

    List<MatchPlayer> findByMatch_IdAndTeamIdAndPlayingXiTrue(Long matchId, Long teamId);

    List<MatchPlayer> findByMatch_IdAndTeamIdAndActiveTrue(Long matchId, Long teamId);
}