package com.scorestream.match.repository;

import com.scorestream.match.entity.Partnership;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PartnershipRepository extends BaseRepository<Partnership, Long> {

    Optional<Partnership> findByInnings_IdAndWicketNumber(Long inningsId, Integer wicketNumber);

    Optional<Partnership> findFirstByInnings_IdAndActiveTrueOrderByWicketNumberDesc(Long inningsId);

    boolean existsByInnings_IdAndWicketNumber(Long inningsId, Integer wicketNumber);

    List<Partnership> findByMatch_IdOrderByWicketNumberAsc(Long matchId);

    List<Partnership> findByInnings_IdOrderByWicketNumberAsc(Long inningsId);

    List<Partnership> findByInnings_IdAndTeamIdOrderByWicketNumberAsc(Long inningsId, Long teamId);

    List<Partnership> findByInnings_IdAndActiveTrue(Long inningsId);

    List<Partnership> findByInnings_IdAndUnbrokenTrue(Long inningsId);
}