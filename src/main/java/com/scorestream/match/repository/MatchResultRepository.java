package com.scorestream.match.repository;

import com.scorestream.match.entity.MatchResult;
import com.scorestream.match.enums.ResultType;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MatchResultRepository extends BaseRepository<MatchResult, Long> {

    Optional<MatchResult> findByMatch_Id(Long matchId);

    boolean existsByMatch_Id(Long matchId);

    List<MatchResult> findByWinnerTeamId(Long winnerTeamId);

    List<MatchResult> findByLoserTeamId(Long loserTeamId);

    List<MatchResult> findByResultType(ResultType resultType);
}