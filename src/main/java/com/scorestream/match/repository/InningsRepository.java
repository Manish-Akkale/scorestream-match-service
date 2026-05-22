package com.scorestream.match.repository;

import com.scorestream.match.entity.Innings;
import com.scorestream.match.enums.InningsStatus;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface InningsRepository extends BaseRepository<Innings, Long> {

    Optional<Innings> findByMatch_IdAndInningsNumber(Long matchId, Integer inningsNumber);

    boolean existsByMatch_IdAndInningsNumber(Long matchId, Integer inningsNumber);

    List<Innings> findByMatch_IdOrderByInningsNumberAsc(Long matchId);

    List<Innings> findByMatch_IdAndStatus(Long matchId, InningsStatus status);

    Optional<Innings> findFirstByMatch_IdAndStatusOrderByInningsNumberDesc(Long matchId, InningsStatus status);
}